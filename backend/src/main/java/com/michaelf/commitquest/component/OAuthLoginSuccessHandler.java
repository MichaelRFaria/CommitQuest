package com.michaelf.commitquest.component;

import com.michaelf.commitquest.service.AsyncService;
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
    private final AsyncService asyncService;

    public OAuthLoginSuccessHandler(GithubService githubService, AsyncService asyncService) {
        this.githubService = githubService;
        this.asyncService = asyncService;
    }

    // On successful authentication, process the user's GitHub account, repositories and commits (last two are done in the background)
    // and redirect them to the index page
    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException {
        OAuth2User principal = (OAuth2User) authentication.getPrincipal();
        githubService.processGithubUser(principal);
        asyncService.syncGithubData(authentication);
        response.sendRedirect("http://localhost:3000"); // assuming nothing has gone wrong, the router will handle redirecting to the dashboard page
    }
}
