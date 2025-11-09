package com.microopenai.blog.controller;

import com.microopenai.blog.DTO.RightsDTO;
import com.microopenai.blog.entity.RoleRights;
import com.microopenai.blog.mapper.RoleRightsMapper;
import com.microopenai.blog.middleware.ResponseResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Api(tags = "角色权限关联管理")
public class RoleRightsController extends BasicController {
    @Autowired
    private RoleRightsMapper mapper;

    @PostMapping("/role-rights")
    @ApiOperation("编辑权限")
    private ResponseResult eidt(@RequestBody RightsDTO rightsDTO) {
        Integer roleId = rightsDTO.getRoleId();
        List<Integer> rightsList = rightsDTO.getList();
        // 先删除已有权限（必须），然后再插入
        mapper.deleteByRoleId(roleId);
        for(int i = 0; i < rightsList.size(); i++) {
            RoleRights roleRights = new RoleRights();
            roleRights.setRoleId(roleId);
            roleRights.setRightsId(rightsList.get(i));
            System.out.println("roleRights");
            System.out.println(roleRights);
            try {
                // 如何已存在，忽略错误
                mapper.insert(roleRights);
            } catch (Exception e) {}
        }
        return new ResponseResult<>("编辑成功");
    }
}
