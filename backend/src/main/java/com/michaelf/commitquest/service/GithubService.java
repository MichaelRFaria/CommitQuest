package com.michaelf.commitquest.service;

import com.michaelf.commitquest.entity.GithubCommit;
import com.michaelf.commitquest.entity.GithubRepo;
import com.michaelf.commitquest.entity.Streak;
import com.michaelf.commitquest.entity.User;
import com.michaelf.commitquest.repository.GithubCommitRepository;
import com.michaelf.commitquest.repository.GithubRepoRepository;
import com.michaelf.commitquest.repository.StreakRepository;
import com.michaelf.commitquest.repository.UserRepository;
import com.michaelf.commitquest.util.GithubCommitDetailedJsonToObj;
import com.michaelf.commitquest.util.GithubCommitJsonToObj;
import com.michaelf.commitquest.util.GithubRepoJsonToObj;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientService;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Set;


// spring boot service to handle all logic that utilises the OAuth token
@Service
public class GithubService {

    private final UserRepository userRepository;
    private final GithubRepoRepository githubRepoRepository;
    private final GithubCommitRepository githubCommitRepository;
    private final StreakRepository streakRepository;
    private final PointsService pointsService;
    private final OAuth2AuthorizedClientService oAuth2AuthorizedClientService;
    private final RestTemplate restTemplate;

    public GithubService(UserRepository userRepository, GithubRepoRepository githubRepoRepository, GithubCommitRepository githubCommitRepository, StreakRepository streakRepository, PointsService pointsService, OAuth2AuthorizedClientService oAuth2AuthorizedClientService) {
        this.userRepository = userRepository;
        this.githubRepoRepository = githubRepoRepository;
        this.githubCommitRepository = githubCommitRepository;
        this.streakRepository = streakRepository;
        this.pointsService = pointsService;
        this.oAuth2AuthorizedClientService = oAuth2AuthorizedClientService;
        this.restTemplate = new RestTemplate();
    }

    // Gets the GitHub user and creates a User in the database, if one does not exist.
    public void processGithubUser(@AuthenticationPrincipal OAuth2User principal) {
        String githubId = principal.getAttribute("id").toString();
        String githubUsername = principal.getAttribute("login").toString();
        String avatarURL = principal.getAttribute("avatar_url").toString();

        Optional<User> optUserInDb = this.userRepository.findByGithubId(githubId);

        if (optUserInDb.isEmpty()) {
            User user = new User(githubId, githubUsername, avatarURL);
            this.userRepository.save(user);

            Streak streak = new Streak(user);
            this.streakRepository.save(streak);
        }
    }

    // method to get all repos from the logged-in user
    public void processGithubRepositories(Authentication authentication) {
        OAuth2AuthorizedClient client = getClient(authentication);

        String accessToken = client.getAccessToken().getTokenValue();

        OAuth2User principal = ((OAuth2AuthenticationToken) authentication).getPrincipal();
        String githubId = principal.getAttribute("id").toString();
        User currentUser = userRepository.findByGithubId(githubId).orElseThrow();

        String url = "https://api.github.com/user/repos?per_page=100"; // we ask for 100 queries for GET requests to reduce amount of API calls
        while (url != null) {
            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", "Bearer " + accessToken);
            HttpEntity<String> entity = new HttpEntity<>(headers);
            ResponseEntity<List<GithubRepoJsonToObj>> response = restTemplate.exchange(url, HttpMethod.GET, entity, new ParameterizedTypeReference<>() {
            });

            List<GithubRepoJsonToObj> repos = response.getBody();

            url = extractNextURL(url, response.getHeaders()); // loop invariant - while there is a next page

            for (GithubRepoJsonToObj jsonRepo : repos) {
                if (githubRepoRepository.findByGithubRepoId(jsonRepo.getGithubRepoId()).isEmpty()) {
                    GithubRepo repo = new GithubRepo(jsonRepo.getGithubRepoId(), jsonRepo.getGithubRepoName(), jsonRepo.getOwner().getGithubOwnerName(), currentUser, jsonRepo.getCreatedAt());
                    githubRepoRepository.save(repo);
                }
            }
        }
    }

    // method that starts the process to retrieve all commits from all of a user's repos
    public void processGithubCommits(Authentication authentication) {
        System.out.println("Starting processing of all commits");
        OAuth2AuthorizedClient client = getClient(authentication);
        String accessToken = client.getAccessToken().getTokenValue();

        OAuth2User principal = ((OAuth2AuthenticationToken) authentication).getPrincipal();
        String githubId = principal.getAttribute("id").toString();
        User currentUser = userRepository.findByGithubId(githubId).orElseThrow();

        List<GithubRepo> repos = githubRepoRepository.findGithubReposByUser(currentUser).orElseThrow();

        for (GithubRepo repo : repos) {
            processGithubCommitsInRepo(repo, currentUser, accessToken);
        }

        System.out.println("Finished processing of all commits");
    }

    // method to get SHA signatures from all commits in a given repo
    private void processGithubCommitsInRepo(GithubRepo repo, User currentUser, String accessToken) {
        System.out.println("Starting processing of commits in " + repo.getGithubRepoName());
        String url = "https://api.github.com/repos/" + currentUser.getGithubUsername() + "/" + repo.getGithubRepoName() + "/commits?per_page=100";
        while (url != null) {
            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", "Bearer " + accessToken);
            HttpEntity<String> entity = new HttpEntity<>(headers);

            ResponseEntity<List<GithubCommitJsonToObj>> response = restTemplate.exchange(url, HttpMethod.GET, entity, new ParameterizedTypeReference<>() {
            });

            List<GithubCommitJsonToObj> commits = response.getBody();

            url = extractNextURL(url, response.getHeaders()); // loop invariant - while there is a next page

            for (GithubCommitJsonToObj commit : commits) {
                if (githubCommitRepository.findByGithubCommitId(commit.getShaValue()).isEmpty()) {
                    processGithubCommitInRepo(commit.getShaValue(), repo, currentUser, accessToken);
                }
            }
        }
    }

    // method that given a GitHub repo and commit will retrieve detailed commit information
    private void processGithubCommitInRepo(String sha, GithubRepo repo, User currentUser, String accessToken) {
        System.out.println("Starting processing commit with sha :" + sha);
        String url = "https://api.github.com/repos/" + currentUser.getGithubUsername() + "/" + repo.getGithubRepoName() + "/commits/" + sha;
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + accessToken);
        HttpEntity<String> entity = new HttpEntity<>(headers);
        ResponseEntity<GithubCommitDetailedJsonToObj> response = restTemplate.exchange(url, HttpMethod.GET, entity, GithubCommitDetailedJsonToObj.class);

        GithubCommitDetailedJsonToObj jsonCommit = response.getBody();

        if (githubCommitRepository.findByGithubCommitId(jsonCommit.getGithubCommitId()).isEmpty()) {
            GithubCommit commit = constructCommit(repo, currentUser, jsonCommit);
            githubCommitRepository.save(commit);
        }
    }

    // helper method to make construction of a GithubCommit entity more readable
    private GithubCommit constructCommit(GithubRepo repo, User currentUser, GithubCommitDetailedJsonToObj jsonCommit) {
        String commitId = jsonCommit.getGithubCommitId();
        Integer additions = jsonCommit.getStats().getAdditions();
        Integer deletions = jsonCommit.getStats().getDeletions();
        Integer pointsAwarded = pointsService.calculateCommitPoints(currentUser, additions, deletions);
        String commitDateStr = jsonCommit.getCommit().getCommitter().getCommittedAt();
        LocalDate commitDateLD = LocalDate.parse(commitDateStr.substring(0, 10));
        Boolean isScoring = commitDateLD.isAfter(currentUser.getCreatedAt());

        if (isScoring) {
            currentUser.addTotalPoints(pointsAwarded);
            userRepository.save(currentUser);
        }

        return new GithubCommit(commitId, additions, deletions, pointsAwarded, repo, currentUser, commitDateLD, isScoring);
    }

    // helper method to extract the next page from the GitHub API's paginated response
    private String extractNextURL(String url, HttpHeaders headers) {
        List<String> links = headers.get("link");

        if (links == null) {
            return null;
        }

        for (String link : links) {
            if (link.contains("rel=\"next\"")) { // <https://api.github.com/repositories/1300192/issues?page=4>; rel="next"
                int linkEnd = link.indexOf('>');
                url = link.substring(1, linkEnd); // https://api.github.com/repositories/1300192/issues?page=4
            } else {
                url = null; // otherwise there is no next page
            }
        }
        return url;
    }

    public String[] getScopes(Authentication authentication) {
        OAuth2AuthorizedClient client = getClient(authentication);

        return client.getAccessToken().getScopes().toArray(new String[0]);
    }

    // helper method to get the OAuth2 client
    // we try to load the client via our private repo scope client registration, if it is null then the user has not given these positions,
    // so we return the client via the basic scope client registration
    // (you may be able to define your own OAuth client classes but this is simpler)
    public OAuth2AuthorizedClient getClient(Authentication authentication) {
        OAuth2AuthorizedClient client = oAuth2AuthorizedClientService.loadAuthorizedClient("github-repo", authentication.getName());

        if (client != null) {
            return client;
        } else {
            return oAuth2AuthorizedClientService.loadAuthorizedClient("github-basic", authentication.getName());
        }
    }
}
