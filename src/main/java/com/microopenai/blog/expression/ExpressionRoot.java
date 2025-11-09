package com.microopenai.blog.expression;

import com.microopenai.blog.domain.LoginUser;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.ArrayList;

/**
 * 自定义权限校验方法
 */
@Component("ex")
public class ExpressionRoot {
    public boolean hasAuthority(String authority) {
        // 获取当前用户的权限
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        LoginUser loginUser = (LoginUser) authentication.getPrincipal();
        ArrayList<String> permissions = loginUser.getPermissions();
        // 判断用户权限集合中是否有存在authority
        return permissions.contains(authority);
    }
}
