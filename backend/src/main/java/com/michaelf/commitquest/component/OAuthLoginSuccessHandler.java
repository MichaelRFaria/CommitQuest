package com.michaelf.commitquest.component;

import com.michaelf.commitquest.service.SyncService;
import com.michaelf.commitquest.service.GithubService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

// This class allows custom logic to run following the successful OAuth authentication process.
@Component
public class OAuthLoginSuccessHandler implements AuthenticationSuccessHandler {

    private final GithubService githubService;

    public OAuthLoginSuccessHandler(GithubService githubService) {
        this.githubService = githubService;
    }

    // On successful authentication, process the user's GitHub account and redirect them to the index page
    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException {
        OAuth2User principal = (OAuth2User) authentication.getPrincipal();
        githubService.processGithubUser(principal);
        response.sendRedirect("http://localhost:3000/dashboard");
    }
}
