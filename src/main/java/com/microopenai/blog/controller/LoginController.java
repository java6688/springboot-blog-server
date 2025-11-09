package com.microopenai.blog.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.microopenai.blog.entity.User;
import com.microopenai.blog.handler.DatabseException;
import com.microopenai.blog.mapper.UserMapper;
import com.microopenai.blog.middleware.ApiResponse;
import com.microopenai.blog.middleware.ResponseResult;
import com.microopenai.blog.service.LoginService;
import com.microopenai.blog.utils.JwtUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Map;

@RestController
@Api(tags = "公共接口")
public class LoginController extends BasicController {
    @Autowired
    private UserMapper userMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;    // 注册时用来加密
    @Autowired
    private LoginService loginService;

    @PostMapping("/register")
    @ApiOperation("注册")
    public ResponseResult<User> Register(@RequestBody User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        int i = userMapper.insert(user);
        if(i > 0) {
            return new ResponseResult<>(user);
        }
        throw new DatabseException("注册失败");
    }
    @PostMapping("/login")
    @ApiOperation("登录")
    public ResponseResult<User> Login(@RequestBody User user) {
        System.out.println("登录接口");
        return loginService.login(user);
    }
    @GetMapping("/logout")
    @ApiOperation("退出登录")
    public ResponseResult Logout() {
        return loginService.logout();
    }
}
