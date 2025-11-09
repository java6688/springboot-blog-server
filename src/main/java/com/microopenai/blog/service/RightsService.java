package com.microopenai.blog.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.microopenai.blog.entity.Rights;
import com.microopenai.blog.entity.RoleRights;
import com.microopenai.blog.entity.UserRole;
import com.microopenai.blog.mapper.RightsMapper;
import com.microopenai.blog.mapper.RoleRightsMapper;
import com.microopenai.blog.mapper.UserRoleMapper;
import com.microopenai.blog.middleware.ResponseResult;
import com.microopenai.blog.states.RoleEnum;
import com.microopenai.blog.states.UserStatusEnum;
import com.microopenai.blog.utils.LoginUserUtil;
import com.microopenai.blog.utils.RedisCache;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

@Service
public class RightsService {
    @Autowired
    private RightsMapper rightsMapper;
    @Autowired
    private RoleRightsMapper roleRightsMapper;
    @Autowired
    private UserRoleMapper userRoleMapper;

    @Transactional(rollbackFor = Exception.class)
    public void insert(Rights rights) {
        // 只能超级管理员添加功能
        rightsMapper.insert(rights);
        RoleRights roleRights = new RoleRights();
        roleRights.setRightsId(rights.getId());
        roleRights.setRoleId(RoleEnum.ROOT.value());
        roleRightsMapper.insert(roleRights);
    }
    @Transactional(rollbackFor = Exception.class)
    public void deleteById(Integer id) {
        rightsMapper.deleteById(id);
        Integer userId = new LoginUserUtil().getUser().getId();
        UserRole userRole = userRoleMapper.selectUserRole(userId);
        roleRightsMapper.deleteByRoleId(userRole.getRoleId());
    }
    public Page<Rights> findByRoleId(int roleId, int index, int size) {
        List<Integer> roleRights = roleRightsMapper.selectByRoleId(roleId);
        QueryWrapper<Rights> rightsQueryWrapper = new QueryWrapper<>();
        rightsQueryWrapper.in("id", roleRights);
        Page<Rights> rightsPage = new Page<>(index, size);
        Page<Rights> menu = rightsMapper.selectPage(rightsPage, rightsQueryWrapper);
        return menu;
    }
    public Page<Rights> findList(Integer index, Integer size, Integer roleId) {
        if(index == null || size == null) {
            // 获取全部数据
            index = 1;
            // 每页展示的记录数，设为一个较大的数
            size = Integer.MAX_VALUE;
        }
        Page<Rights> rightsPage = new Page<>(index, size);
        Page<Rights> list;
        if(roleId == null) {
            list = rightsMapper.selectPage(rightsPage, null);
            list.setRecords(mapData(list.getRecords()));
        } else {
            // 编辑角色权限时，需要传角色id
            list = rightsMapper.selectMyPage(rightsPage, roleId);
        }
        return list;
    }
    public List mapData(List list) {
        ArrayList<Rights> mapList = new ArrayList<>();

        buildChildren(mapList, list, null);
        System.out.println("mapList");
        System.out.println(mapList);
        return mapList;
    }
    // 递归方法
    public void buildChildren(List<Rights> children, List<Rights> list, Integer parentId) {
        for(int i = 0; i < list.size(); i++) {
            Rights rights = list.get(i);
            System.out.println("data");
            System.out.println(rights);
            if(
                    (Objects.isNull(parentId) && Objects.isNull(rights.getParentId()))
                    ||
                    (!Objects.isNull(rights.getParentId()) && rights.getParentId().equals(parentId))
            ) {
                // 一级，无parengId
                children.add(rights);
                System.out.println("children");
                System.out.println(children);
                buildChildren(rights.getChildren(), list, rights.getId());
            }
        }
    }
}
