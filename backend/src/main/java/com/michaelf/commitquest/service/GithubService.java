package com.michaelf.commitquest.service;

import com.michaelf.commitquest.entity.GithubRepository;
import com.michaelf.commitquest.entity.User;
import com.michaelf.commitquest.repository.GithubRepositoryRepository;
import com.michaelf.commitquest.repository.UserRepository;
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
import org.springframework.security.oauth2.core.OAuth2AccessToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;
import java.util.Optional;


@Service
public class GithubService {

    private final UserRepository userRepository;
    private final GithubRepositoryRepository githubRepositoryRepository;
    private final OAuth2AuthorizedClientService oAuth2AuthorizedClientService;
    private final RestTemplate restTemplate;

    public GithubService(UserRepository userRepository, GithubRepositoryRepository githubRepositoryRepository, OAuth2AuthorizedClientService oAuth2AuthorizedClientService) {
        this.userRepository = userRepository;
        this.githubRepositoryRepository = githubRepositoryRepository;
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
        headers.set("Authorization","Bearer " + accessToken);
        HttpEntity<String> entity = new HttpEntity<>(headers);
        ResponseEntity<List<GithubRepoJsonToObj>> response = restTemplate.exchange(url, HttpMethod.GET, entity, new ParameterizedTypeReference<List<GithubRepoJsonToObj>>() {});

        List<GithubRepoJsonToObj> repos = response.getBody();

        OAuth2User principal = ((OAuth2AuthenticationToken) authentication).getPrincipal();
        String githubId = principal.getAttribute("id").toString();
        User currentUser = userRepository.findByGithubId(githubId).orElseThrow();

        for (GithubRepoJsonToObj jsonRepo : repos) {
            if (githubRepositoryRepository.findByGithubRepoId(jsonRepo.getGithubRepoId()).isEmpty()) {
                GithubRepository repo = new GithubRepository(jsonRepo.getGithubRepoId(), jsonRepo.getGithubRepoName(), jsonRepo.getOwner().getGithubOwnerName(), currentUser, jsonRepo.getCreatedAt());
                githubRepositoryRepository.save(repo);
            }
        }
    }
}
