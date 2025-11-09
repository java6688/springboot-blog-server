package com.microopenai.blog.service.impl;

import com.microopenai.blog.entity.Rights;
import com.microopenai.blog.entity.Role;
import com.microopenai.blog.entity.User;
import com.microopenai.blog.domain.LoginUser;
import com.microopenai.blog.entity.UserRole;
import com.microopenai.blog.mapper.UserRoleMapper;
import com.microopenai.blog.middleware.ResponseResult;
import com.microopenai.blog.service.LoginService;
import com.microopenai.blog.utils.JwtUtil;
import com.microopenai.blog.utils.RedisCache;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class LoginServiceImpl implements LoginService {
    @Autowired
    private AuthenticationManager authenticationManager;
     @Autowired
     private RedisCache redisCache;
     @Autowired
     private UserRoleMapper userRoleMapper;
    @Override
    public ResponseResult login(User user) {
        // 1.AuthenticationManager authenticatt进行用户认证
        UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword());
        // 如果认证不通过则authenticate为null
        Authentication authenticate = authenticationManager.authenticate(authenticationToken);
        // 2.如果认证没通过给出对应提示
        if(Objects.isNull(authenticate)) {
            throw new RuntimeException("认证不成功，登录失败！");
        }
        // 3.如果认证通过，使用userId生成token，并存入ResponseResult返回
        LoginUser loginUser = (LoginUser) authenticate.getPrincipal();
        String userId = loginUser.getUser().getId().toString();
        System.out.println("userid:"+userId);
        String token = JwtUtil.createJWT(userId);
        // 4.把完整信息存入redis userId作为key
        Map<String, Object> data = new HashMap<>();

        List<UserRole> menu =  userRoleMapper.selectMenuByUserId(loginUser.getUser().getId());
        data.put("token", token);
        data.put("username", loginUser.getUsername());
        Role role = new Role();
        role.setName(menu.get(0).getRoleName());
        role.setId(menu.get(0).getRoleId());
        role.setRoleKey(menu.get(0).getRoleKey());
        data.put("role", role);
        ArrayList<Map> rightsList = new ArrayList<>();
        for(UserRole userRole: menu) {
            HashMap<String, Object> map = new HashMap<>();
            map.put("id", userRole.getRightsId());
            map.put("name", userRole.getRightsName());
            map.put("key", userRole.getRightsKey());
            map.put("path", userRole.getPath());
            rightsList.add(map);
        }
        data.put("menu", rightsList);
        redisCache.setCacheObject("login:"+userId, loginUser);
        return new ResponseResult<>(200, "登录成功！", data);
    }

    @Override
    public ResponseResult logout() {
        UsernamePasswordAuthenticationToken authentication = (UsernamePasswordAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();
        LoginUser loginUser = (LoginUser) authentication.getPrincipal();
        String userId = loginUser.getUser().getId().toString();
        // 删除redis中的值，下次请求获取不到值返回用户未登录
        redisCache.deleteObject("login:" + userId);
        return new ResponseResult(200, "注销成功！");
    }
}
