package com.microopenai.blog.service;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.microopenai.blog.entity.Article;
import com.microopenai.blog.entity.User;
import com.microopenai.blog.entity.UserRole;
import com.microopenai.blog.mapper.UserMapper;
import com.microopenai.blog.mapper.UserRoleMapper;
import com.microopenai.blog.states.UserStatusEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.EnumSet;
import java.util.List;
import java.util.Objects;

@Service
public class UserServise {
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private UserRoleMapper userRoleMapper;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Transactional(rollbackFor = Exception.class)
    public void insert(User user) {
        if(user.getStatus() == null) {
            user.setStatus(UserStatusEnum.NORMAL.value());
        }
        userMapper.insert(user);
        // 用户添加成功再添加角色
//        List<Integer> roleTypes = user.getRoleTypes();
//        for(Integer roleType: roleTypes) {
//            UserRole userRole = new UserRole();
//            userRole.setUserId(user.getId());
//            userRole.setRoleId(roleType);
//            userRoleMapper.insert(userRole);
//        }
        UserRole userRole = new UserRole();
        userRole.setUserId(user.getId());
        userRole.setRoleId(user.getRoleType());
        userRoleMapper.insert(userRole);
    }
    @Transactional(rollbackFor = Exception.class)
    public void update(User user) {
        UpdateWrapper<User> userUpdateWrapper = new UpdateWrapper<>();
        userUpdateWrapper.eq("id", user.getId());
        String avatar = user.getAvatar();
        String password = user.getPassword();
        String nickname = user.getNickname();
        Integer status = user.getStatus();

        EnumSet<UserStatusEnum> userStatusEnums = EnumSet.allOf(UserStatusEnum.class);

        if(avatar != null && !avatar.isEmpty()) {
            userUpdateWrapper.set("avatar", avatar);
        }
        if(password != null && !password.isEmpty()) {
            userUpdateWrapper.set("password", passwordEncoder.encode(password));
        }
        if(nickname != null && !nickname.isEmpty()) {
            userUpdateWrapper.set("nickname", nickname);
        }
        if(status != null && userStatusEnums.contains(UserStatusEnum.values()[status])) {
            userUpdateWrapper.set("status", status);
        }
        userMapper.update(null, userUpdateWrapper);

        Integer roleType = user.getRoleType();
        if(Objects.isNull(roleType)) return;
        // 先删除有的角色，再重新创建
        // userRoleMapper.deleteByUserId(user.getId());
        UserRole userRole = new UserRole();
        userRole.setUserId(user.getId());
        userRole.setRoleId(roleType);
        userRoleMapper.updateByUserId(userRole);
        // userRoleMapper.insert(userRole);
//        for(Integer roleType: roleTypes) {
//            UserRole userRole = new UserRole();
//            userRole.setUserId(user.getId());
//            userRole.setRoleId(roleType);
//            userRoleMapper.insert(userRole);
//        }
    }
}
