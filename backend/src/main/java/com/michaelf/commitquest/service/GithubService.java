package com.michaelf.commitquest.service;

import com.michaelf.commitquest.entity.User;
import com.michaelf.commitquest.repository.UserRepository;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
public class GithubService {

    private final UserRepository userRepository;

    public GithubService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User processGithubUser(@AuthenticationPrincipal OAuth2User principal) {
        String githubId = principal.getAttribute("id").toString();
        String githubUsername = principal.getAttribute("login").toString();
        String avatarURL = principal.getAttribute("avatar_url").toString();
        System.out.println(githubId);
        System.out.println(githubUsername);
        System.out.println(avatarURL);

        Optional<User> optUserInDb = this.userRepository.findByGithubId(githubId);

        if (optUserInDb.isPresent()) {
            return optUserInDb.get();
        } else {
            User user = new User(githubId, githubUsername, avatarURL);
            return this.userRepository.save(user);
        }
    }
}
