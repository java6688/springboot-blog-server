package com.microopenai.blog.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.microopenai.blog.entity.Rights;
import com.microopenai.blog.entity.User;
import com.microopenai.blog.entity.UserRole;
import com.microopenai.blog.mapper.UserRoleMapper;
import com.microopenai.blog.middleware.ApiResponse;
import com.microopenai.blog.middleware.ResponseResult;
import com.microopenai.blog.utils.LoginUserUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.models.auth.In;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Api(tags = "用户角色管理",description = "提供用户角色相关的Rest API")
public class UserRoleController extends BasicController {
    @Autowired
    private UserRoleMapper mapper;
    @Autowired
    private LoginUserUtil loginUserUtil;
    @GetMapping("/user/rights")
    @ApiOperation("根据用户查找角色权限")
    public ResponseResult<List<UserRole>> getMenuByUser() {
        List<UserRole> menu = mapper.selectMenuByUserId(loginUserUtil.getUser().getId());
        return new ResponseResult<>(200, "查询成功", menu);
    }
    @GetMapping("/rights")
    @ApiOperation("根据橘色查找角色权限")
    public ResponseResult<List<UserRole>> getMenuByRole(Integer roleId) {
        List<UserRole> menu = mapper.selectMenuByRoleId(roleId);
        return new ResponseResult<>(200, "查询成功", menu);
    }
}
