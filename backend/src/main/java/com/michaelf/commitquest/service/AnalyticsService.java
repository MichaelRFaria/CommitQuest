package com.michaelf.commitquest.service;

import com.michaelf.commitquest.entity.User;
import com.michaelf.commitquest.repository.GithubCommitRepository;
import com.michaelf.commitquest.repository.UserRepository;
import com.michaelf.commitquest.util.CodePerDayObj;
import com.michaelf.commitquest.util.CommitsPerDayObj;
import com.michaelf.commitquest.util.CommitsPerRepoObj;
import com.michaelf.commitquest.util.PointsPerDayObj;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AnalyticsService {

    public final UserRepository userRepository;
    public final GithubCommitRepository githubCommitRepository;

    public AnalyticsService(UserRepository userRepository, GithubCommitRepository githubCommitRepository) {
        this.userRepository = userRepository;
        this.githubCommitRepository = githubCommitRepository;
    }

    public List<CommitsPerDayObj> getCommitsPerDay(@AuthenticationPrincipal OAuth2User principal) {
        String githubId = principal.getAttribute("id").toString();

        Optional<User> optUserInDb = this.userRepository.findByGithubId(githubId);

        if (optUserInDb.isEmpty()) {
            return null; // todo error handling
        }

        User userInDb = optUserInDb.get();

        return this.githubCommitRepository.findGithubCommitByUserGroupByDay(userInDb.getId());
    }

    public List<CommitsPerRepoObj> getCommitsPerRepo(@AuthenticationPrincipal OAuth2User principal) {
        String githubId = principal.getAttribute("id").toString();

        Optional<User> optUserInDb = this.userRepository.findByGithubId(githubId);

        if (optUserInDb.isEmpty()) {
            return null; // todo error handling
        }

        User userInDb = optUserInDb.get();

        return this.githubCommitRepository.findGithubCommitByUserGroupByRepo(userInDb.getId());
    }

    public List<PointsPerDayObj> getPointsPerDay(@AuthenticationPrincipal OAuth2User principal) {
        String githubId = principal.getAttribute("id").toString();

        Optional<User> optUserInDb = this.userRepository.findByGithubId(githubId);

        if (optUserInDb.isEmpty()) {
            return null; // todo error handling
        }

        User userInDb = optUserInDb.get();

        return this.githubCommitRepository.findPointsAwardedByUserGroupByDay(userInDb.getId());
    }

    public List<CodePerDayObj> getCodePerDay(@AuthenticationPrincipal OAuth2User principal) {
        String githubId = principal.getAttribute("id").toString();

        Optional<User> optUserInDb = this.userRepository.findByGithubId(githubId);

        if (optUserInDb.isEmpty()) {
            return null; // todo error handling
        }

        User userInDb = optUserInDb.get();

        return this.githubCommitRepository.findAdditionsAndDeletionsAwardedByUserGroupByDay(userInDb.getId());
    }
}
