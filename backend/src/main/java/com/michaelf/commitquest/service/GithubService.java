package com.michaelf.commitquest.service;

import com.michaelf.commitquest.entity.*;
import com.michaelf.commitquest.repository.*;
import com.michaelf.commitquest.dto.GithubCommitDetailedJsonToObj;
import com.michaelf.commitquest.dto.GithubCommitJsonToObj;
import com.michaelf.commitquest.dto.GithubRepoJsonToObj;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientService;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.Optional;


// spring boot service to handle all logic that utilises the OAuth token
@Service
public class GithubService {

    private final UserRepository userRepository;
    private final GithubRepoRepository githubRepoRepository;
    private final GithubCommitRepository githubCommitRepository;
    private final StreakRepository streakRepository;
    private final SyncStatusRepository syncStatusRepository;
    private final PointsService pointsService;
    private final OAuth2AuthorizedClientService oAuth2AuthorizedClientService;
    private final RestTemplate restTemplate;

    public GithubService(UserRepository userRepository, GithubRepoRepository githubRepoRepository, GithubCommitRepository githubCommitRepository, StreakRepository streakRepository, SyncStatusRepository syncStatusRepository, PointsService pointsService, OAuth2AuthorizedClientService oAuth2AuthorizedClientService) {
        this.userRepository = userRepository;
        this.githubRepoRepository = githubRepoRepository;
        this.githubCommitRepository = githubCommitRepository;
        this.streakRepository = streakRepository;
        this.syncStatusRepository = syncStatusRepository;
        this.pointsService = pointsService;
        this.oAuth2AuthorizedClientService = oAuth2AuthorizedClientService;
        this.restTemplate = new RestTemplate();
    }

    // Gets the GitHub user and creates a User in the database, if one does not exist.
    public void processGithubUser(@AuthenticationPrincipal OAuth2User principal) {
        if (principal == null) {
            System.out.println("principal is null, user is not authenticated");
            return; // todo could add better exit flow
        }

        String githubId = principal.getAttribute("id").toString();
        String githubUsername = principal.getAttribute("login").toString();
        String avatarURL = principal.getAttribute("avatar_url").toString();

        Optional<User> optUserInDb = this.userRepository.findByGithubId(githubId);

        // if user does not exist in database, create user in database
        if (optUserInDb.isEmpty()) {
            User user = new User(githubId, githubUsername, avatarURL);
            this.userRepository.save(user);

            Streak streak = new Streak(user);
            this.streakRepository.save(streak);

            SyncStatus syncStatus = new SyncStatus(user);
            this.syncStatusRepository.save(syncStatus);
        }
    }

    // method to get all repos from the logged-in user from GitHub
    public void processGithubRepositories(Authentication authentication) {
        if (authentication == null) {
            System.out.println("authentication is null, user is not authenticated");
            return; // todo could add better exit flow
        }

        System.out.println("Starting processing of all repos");
        // get the current user
        OAuth2AuthorizedClient client = getClient(authentication);

        String accessToken = client.getAccessToken().getTokenValue();

        OAuth2User principal = ((OAuth2AuthenticationToken) authentication).getPrincipal();
        String githubId = principal.getAttribute("id").toString();
        User currentUser = userRepository.findByGithubId(githubId).orElseThrow();

        String url = "https://api.github.com/user/repos?per_page=100"; // we ask for 100 queries for GET requests to reduce amount of API calls made

        while (url != null) {
            // send request to GitHub API
            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", "Bearer " + accessToken);
            HttpEntity<String> entity = new HttpEntity<>(headers);
            ResponseEntity<List<GithubRepoJsonToObj>> response = restTemplate.exchange(url, HttpMethod.GET, entity, new ParameterizedTypeReference<>() {
            });

            // get list of repos
            List<GithubRepoJsonToObj> repos = response.getBody();

            // if there is a next page of repositories then we update the loop invariant to retrieve that page next
            url = extractNextURL(url, response.getHeaders()); // loop invariant - while there is a next page

            // for each repo retrieved, we check if it already exists in the database, if it does not, then we save it
            // otherwise we check if the database does exist in the database but has been renamed, if this is the case, then we rename it
            for (GithubRepoJsonToObj jsonRepo : repos) {

                System.out.println("processing repo called " + jsonRepo.getGithubRepoName());
                Optional<GithubRepo> optRepo = githubRepoRepository.findByGithubRepoId(jsonRepo.getGithubRepoId());

                if (optRepo.isEmpty()) { // if repo does not exist, save repo
                    GithubRepo newRepo = new GithubRepo(jsonRepo.getGithubRepoId(), jsonRepo.getGithubRepoName(), currentUser, jsonRepo.getCreatedAt());
                    githubRepoRepository.save(newRepo);
                } else if (!Objects.equals(githubRepoRepository.findByGithubRepoId(jsonRepo.getGithubRepoId()).get().getGithubRepoName(), jsonRepo.getGithubRepoName())) { // otherwise, if repo exists, but if the name is mismatched, rename the repo
                    GithubRepo repoInDb = optRepo.get();
                    System.out.println("renaming repo in db called " + repoInDb.getGithubRepoName() + " to " + jsonRepo.getGithubRepoName());

                    repoInDb.setGithubRepoName(jsonRepo.getGithubRepoName());
                    githubRepoRepository.save(repoInDb);
                }

            }
        }
        System.out.println("Finished processing of all repos");
    }

    // method that starts the process to retrieve all commits from all of a user's repos
    // starts by getting all repos from the db
    public void processGithubCommits(Authentication authentication) {
        if (authentication == null) {
            System.out.println("authentication is null, user is not authenticated");
            return; // todo could add better exit flow
        }

        System.out.println("Starting processing of all commits");
        // get the current user
        OAuth2AuthorizedClient client = getClient(authentication);
        String accessToken = client.getAccessToken().getTokenValue();

        OAuth2User principal = ((OAuth2AuthenticationToken) authentication).getPrincipal();
        String githubId = principal.getAttribute("id").toString();
        User currentUser = userRepository.findByGithubId(githubId).orElseThrow();

        // get the user's repositories from our database
        List<GithubRepo> repos = githubRepoRepository.findGithubReposByUser(currentUser).orElseThrow();

        // for each repository saved in our db, get corresponding commits from the GitHub API
        for (GithubRepo repo : repos) {
            processGithubCommitsInRepo(repo, currentUser, accessToken);
        }

        System.out.println("Finished processing of all commits");
    }

    // method to get SHA hashes from all commits in a given repo from the GitHub API
    // we will then use this SHA hashes to request for commit metadata from the GitHub API
    private void processGithubCommitsInRepo(GithubRepo repo, User currentUser, String accessToken) {
        System.out.println("Starting processing of commits in " + repo.getGithubRepoName());
        String url = "https://api.github.com/repos/" + currentUser.getGithubUsername() + "/" + repo.getGithubRepoName() + "/commits?per_page=100"; // we ask for 100 queries for GET requests to reduce amount of API calls made

        // send request to GitHub API
        while (url != null) {
            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", "Bearer " + accessToken);
            HttpEntity<String> entity = new HttpEntity<>(headers);

            try {
                ResponseEntity<List<GithubCommitJsonToObj>> response = restTemplate.exchange(url, HttpMethod.GET, entity, new ParameterizedTypeReference<>() {
                });

                List<GithubCommitJsonToObj> commits = response.getBody();

                // if there is a next page of commits then we update the loop invariant to retrieve that page next
                url = extractNextURL(url, response.getHeaders()); // loop invariant - while there is a next page

                // for each commit, if the commit is not already in our database, we save it in our database
                for (GithubCommitJsonToObj commit : commits) {
                    if (githubCommitRepository.findByGithubCommitId(commit.getShaValue()).isEmpty()) {
                        processGithubCommitInRepo(commit.getShaValue(), repo, currentUser, accessToken);
                    }
                }
            } catch (HttpClientErrorException.NotFound e) {
                // repo has been deleted or is private, we just ignore
                // if repo is deleted, it should stay in db for our stats, alternatively user can delete/reset account to fully remove it from the database
                System.out.println(repo.getGithubRepoName() + " has either been deleted or is a private repo");
                return;
            }
        }
    }

    // method that given a GitHub repo and commit will retrieve commit metadata from the GitHub API
    private void processGithubCommitInRepo(String sha, GithubRepo repo, User currentUser, String accessToken) {
        System.out.println("Starting processing commit with sha :" + sha);
        // get commit metadata from the GitHub API
        String url = "https://api.github.com/repos/" + currentUser.getGithubUsername() + "/" + repo.getGithubRepoName() + "/commits/" + sha;
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + accessToken);
        HttpEntity<String> entity = new HttpEntity<>(headers);
        ResponseEntity<GithubCommitDetailedJsonToObj> response = restTemplate.exchange(url, HttpMethod.GET, entity, GithubCommitDetailedJsonToObj.class);

        GithubCommitDetailedJsonToObj jsonCommit = response.getBody();

        // if the commit does not exist in our database save it,
        // we already check this in the previous method but this is still good for safety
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
        Boolean isScoring = commitDateLD.isAfter(currentUser.getCreatedAt().minusDays(1));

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

    // get the list OAuth scopes (permissions) that the user has granted to CommitQuest
    public String[] getScopes(Authentication authentication) {
        OAuth2AuthorizedClient client = getClient(authentication);

        return client.getAccessToken().getScopes().toArray(new String[0]);
    }

    // helper method to get the OAuth2 client
    // we try to load the client via our private repo scope client registration, if it is null then the user has not given these permissions,
    // so we return the client via the basic scope client registration
    public OAuth2AuthorizedClient getClient(Authentication authentication) {
        OAuth2AuthorizedClient client = oAuth2AuthorizedClientService.loadAuthorizedClient("github-repo", authentication.getName());

        if (client != null) {
            return client;
        } else {
            return oAuth2AuthorizedClientService.loadAuthorizedClient("github-basic", authentication.getName());
        }
    }
}
