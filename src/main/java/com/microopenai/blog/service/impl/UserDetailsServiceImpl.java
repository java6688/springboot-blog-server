package com.microopenai.blog.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.microopenai.blog.entity.User;
import com.microopenai.blog.entity.UserRole;
import com.microopenai.blog.mapper.UserMapper;
import com.microopenai.blog.domain.LoginUser;
import com.microopenai.blog.mapper.UserRoleMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service    // 实现类注入spring容器
public class UserDetailsServiceImpl implements UserDetailsService {
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private UserRoleMapper userRoleMapper;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        System.out.println("loadUserByUsername");
        // 查询用户信息
        QueryWrapper<User> userQueryWrapper = new QueryWrapper<>();
        userQueryWrapper.eq("username", username);
        User user = userMapper.selectOne(userQueryWrapper);

        // 如果没有查询到用户抛出异常
        if(Objects.isNull(user)) {
            throw new RuntimeException("用户名或者密码有误！");
        }
        // 用户存在，把数据封装成UserDetails返回
        // TODO 查询对应的权限信息
        // ArrayList<String> rightsList = new ArrayList<>(Arrays.asList("root", "admin"));
        System.out.println("查询前rightsList:"+user.getId());
        List<UserRole> userRoles = userRoleMapper.selectMenuByUserId(user.getId());
        ArrayList<String> rightsList = new ArrayList<>();
        for(UserRole data: userRoles) {
            rightsList.add(data.getRightsKey());
        }
        System.out.println("rightsList:");
        System.out.println(rightsList);
        return new LoginUser(user, rightsList);
    }
}
