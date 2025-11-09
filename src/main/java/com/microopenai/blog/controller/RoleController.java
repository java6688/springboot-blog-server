package com.microopenai.blog.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.microopenai.blog.entity.Role;
import com.microopenai.blog.handler.DatabseException;
import com.microopenai.blog.mapper.RoleMapper;
import com.microopenai.blog.middleware.ResponseResult;
import com.microopenai.blog.service.RightsService;
import com.microopenai.blog.service.RoleService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Api(tags = "角色管理")
public class RoleController extends BasicController {

    @Autowired
    private RoleMapper roleMapper;
    @Autowired
    private RoleService roleService;

    @GetMapping("/role/list")
    @ApiOperation("查找角色列表")
    public ResponseResult<List<Role>> getRoleList() {
        System.out.println("查找角色列表");
//        List<Role> roleList = roleMapper.selectList(null);
        List list = roleService.selectList();
        return new ResponseResult<>(list);
    }
    @GetMapping("/role/{id}")
    @ApiOperation("查找角色信息")
    public ResponseResult<Role> findRole(@PathVariable int id) {
        Role role = roleMapper.selectById(id);
        return new ResponseResult<>(role);
    }
    @PostMapping("/role")
    @ApiOperation("添加角色")
//    @ApiImplicitParams({
//        @ApiImplicitParam(name = "label", value = "角色名称"),
//        @ApiImplicitParam(name = "value", value = "角色值"),
//    })
    public ResponseResult<Role> addRole(@RequestBody Role role) {
        System.out.println("role" + role);
        int i = roleMapper.insert(role);
        System.out.println(i);
        if(i > 0) {
            return new ResponseResult(role);
        }
        throw new DatabseException("插入数据失败");
    }
    @PutMapping("/role")
    @ApiOperation("编辑角色")
    public ResponseResult<Role> editRole(@RequestBody Role role) {
        System.out.println("role" + role);
        int i = roleMapper.updateById(role);
        System.out.println(i);
        if(i > 0) {
            return new ResponseResult(role);
        }
        throw new DatabseException("更新数据失败");
    }
    @DeleteMapping("/role/{id}")
    @ApiOperation("删除角色")
    public ResponseResult<Role> deleteRole(@PathVariable int id) {
        System.out.println(id);
        int i = roleMapper.deleteById(id);
        if(i > 0) {
            return new ResponseResult("删除角色成功");
        }
        throw new DatabseException("删除角色失败");
    }
}
