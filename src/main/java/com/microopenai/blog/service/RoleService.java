package com.microopenai.blog.service;

import com.microopenai.blog.entity.Role;
import com.microopenai.blog.mapper.RoleMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleService {
    @Autowired
    private RoleMapper roleMapper;

    public List selectList() {
        List<Role> roles = roleMapper.selectList(null);
        return roles;
    }
}
