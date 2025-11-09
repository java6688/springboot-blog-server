package com.microopenai.blog.utils;

import com.microopenai.blog.domain.LoginUser;
import com.microopenai.blog.entity.User;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class LoginUserUtil {

    private User user;

    public User getUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        LoginUser principal = (LoginUser) authentication.getPrincipal();
        User user = principal.getUser();
        return user;
    }
}
