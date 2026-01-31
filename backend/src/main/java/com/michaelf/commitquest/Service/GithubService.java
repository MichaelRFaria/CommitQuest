package com.michaelf.commitquest.Service;

import com.michaelf.commitquest.Entity.User;
import org.springframework.stereotype.Service;


// this class should handle communications with github after the oauth process has finished (oauth code received)
@Service
public class GithubService {
    /* todo:
    *   add classes for:
    *   code to token
    *   token to profile
    *   profile to user */

    public User processGithubUser(/* access token*/) {
        return null;
    }
}
