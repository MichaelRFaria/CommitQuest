package com.michaelf.commitquest.service;

import com.michaelf.commitquest.entity.Commit;
import com.michaelf.commitquest.entity.GithubRepo;
import com.michaelf.commitquest.entity.User;
import com.michaelf.commitquest.repository.CommitRepository;
import com.michaelf.commitquest.repository.GithubRepoRepository;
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

import java.util.List;
import java.util.Optional;


@Service
public class GithubService {

    private final UserRepository userRepository;
    private final GithubRepoRepository githubRepoRepository;
    private final CommitRepository commitRepository;
    private final OAuth2AuthorizedClientService oAuth2AuthorizedClientService;
    private final RestTemplate restTemplate;

    public GithubService(UserRepository userRepository, GithubRepoRepository githubRepoRepository, CommitRepository commitRepository, OAuth2AuthorizedClientService oAuth2AuthorizedClientService) {
        this.userRepository = userRepository;
        this.githubRepoRepository = githubRepoRepository;
        this.commitRepository = commitRepository;
        this.oAuth2AuthorizedClientService = oAuth2AuthorizedClientService;
        this.restTemplate = new RestTemplate();
    }

    // Gets the GitHub user and creates a User in the database, if one does not exist.
    public void processGithubUser(@AuthenticationPrincipal OAuth2User principal) {
        String githubId = principal.getAttribute("id").toString();
        String githubUsername = principal.getAttribute("login").toString();
        String avatarURL = principal.getAttribute("avatar_url").toString();
        System.out.println(githubId);
        System.out.println(githubUsername);
        System.out.println(avatarURL);

        Optional<User> optUserInDb = this.userRepository.findByGithubId(githubId);

        if (optUserInDb.isEmpty()) {
            User user = new User(githubId, githubUsername, avatarURL);
            this.userRepository.save(user);
        }
    }

    public void processGithubRepositories(Authentication authentication) {
        OAuth2AuthorizedClient client = oAuth2AuthorizedClientService.loadAuthorizedClient("github", authentication.getName());

        String accessToken = client.getAccessToken().getTokenValue();

        String url = "https://api.github.com/user/repos";
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + accessToken);
        HttpEntity<String> entity = new HttpEntity<>(headers);
        ResponseEntity<List<GithubRepoJsonToObj>> response = restTemplate.exchange(url, HttpMethod.GET, entity, new ParameterizedTypeReference<List<GithubRepoJsonToObj>>() {
        });

        List<GithubRepoJsonToObj> repos = response.getBody();

        OAuth2User principal = ((OAuth2AuthenticationToken) authentication).getPrincipal();
        String githubId = principal.getAttribute("id").toString();
        User currentUser = userRepository.findByGithubId(githubId).orElseThrow();

        for (GithubRepoJsonToObj jsonRepo : repos) {
            if (githubRepoRepository.findByGithubRepoId(jsonRepo.getGithubRepoId()).isEmpty()) {
                GithubRepo repo = new GithubRepo(jsonRepo.getGithubRepoId(), jsonRepo.getGithubRepoName(), jsonRepo.getOwner().getGithubOwnerName(), currentUser, jsonRepo.getCreatedAt());
                githubRepoRepository.save(repo);
            }
        }
    }

    public void processGithubCommits(Authentication authentication) {
        System.out.println("Starting processing of all commits");
        OAuth2AuthorizedClient client = oAuth2AuthorizedClientService.loadAuthorizedClient("github", authentication.getName());

        String accessToken = client.getAccessToken().getTokenValue();

        OAuth2User principal = ((OAuth2AuthenticationToken) authentication).getPrincipal();
        String githubId = principal.getAttribute("id").toString();
        User currentUser = userRepository.findByGithubId(githubId).orElseThrow();

        List<GithubRepo> repos = githubRepoRepository.findGithubReposByUser(currentUser).orElseThrow();

        for (GithubRepo repo : repos) {
            processGithubCommitsInRepo(repo, currentUser, accessToken);
        }

//        String url = "https://api.github.com/repos" + currentUser.getGithubUsername() + "";
//        HttpHeaders headers = new HttpHeaders();
//        headers.set("Authorization", "Bearer " + accessToken);
//        HttpEntity<String> entity = new HttpEntity<>(headers);
//        ResponseEntity<List<GithubRepoJsonToObj>> response = restTemplate.exchange(url, HttpMethod.GET, entity, new ParameterizedTypeReference<List<GithubRepoJsonToObj>>() {
//        });
//
//        List<GithubRepoJsonToObj> repos = response.getBody();
//
//
//        for (GithubRepoJsonToObj jsonRepo : repos) {
//            if (githubRepoRepository.findByGithubRepoId(jsonRepo.getGithubRepoId()).isEmpty()) {
//                GithubRepo repo = new GithubRepo(jsonRepo.getGithubRepoId(), jsonRepo.getGithubRepoName(), jsonRepo.getOwner().getGithubOwnerName(), currentUser, jsonRepo.getCreatedAt());
//                githubRepoRepository.save(repo);
//            }
//        }
    }

    public void processGithubCommitsInRepo(GithubRepo repo, User currentUser, String accessToken) {
        System.out.println("Starting processing of commits in " + repo.getGithubRepoName());

        String url = "https://api.github.com/repos/" + currentUser.getGithubUsername() + "/" + repo.getGithubRepoName() + "/commits";
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + accessToken);
        HttpEntity<String> entity = new HttpEntity<>(headers);
        ResponseEntity<List<GithubCommitJsonToObj>> response = restTemplate.exchange(url, HttpMethod.GET, entity, new ParameterizedTypeReference<List<GithubCommitJsonToObj>>() {
        });

        List<GithubCommitJsonToObj> commits = response.getBody();

        for (GithubCommitJsonToObj commit : commits) {
            if (commitRepository.findByGithubCommitId(commit.getShaValue()).isEmpty()) {
                processGithubCommitInRepo(commit.getShaValue(), repo, currentUser, accessToken);
            }
        }
    }

    public void processGithubCommitInRepo(String sha, GithubRepo repo, User currentUser, String accessToken) {
        System.out.println("Starting processing commit with sha :" + sha);

        String url = "https://api.github.com/repos/" + currentUser.getGithubUsername() + "/" + repo.getGithubRepoName() + "/commits/" + sha;
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + accessToken);
        HttpEntity<String> entity = new HttpEntity<>(headers);
        ResponseEntity<GithubCommitDetailedJsonToObj> response = restTemplate.exchange(url, HttpMethod.GET, entity, GithubCommitDetailedJsonToObj.class);

        GithubCommitDetailedJsonToObj jsonCommit = response.getBody();

        if (commitRepository.findByGithubCommitId(jsonCommit.getGithubCommitId()).isEmpty()) {
            // todo pointsAwarded parameter should be a method call to the point calculating method
            Commit commit = new Commit(jsonCommit.getGithubCommitId(), jsonCommit.getStats().getAdditions(), jsonCommit.getStats().getDeletions(), 0, repo, currentUser.getGithubUsername(), jsonCommit.getCommit().getCommitter().getCommittedAt());
            commitRepository.save(commit);
        }
    }
}
