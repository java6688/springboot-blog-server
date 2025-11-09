package com.microopenai.blog.service;

import com.microopenai.blog.entity.User;
import com.microopenai.blog.middleware.ResponseResult;

public interface LoginService {
    ResponseResult<User> login(User user);

    ResponseResult logout();
}
