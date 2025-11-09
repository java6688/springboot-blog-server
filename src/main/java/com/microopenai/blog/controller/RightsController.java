package com.microopenai.blog.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.microopenai.blog.DTO.RightsDTO;
import com.microopenai.blog.entity.Rights;
import com.microopenai.blog.entity.Rights;
import com.microopenai.blog.entity.RoleRights;
import com.microopenai.blog.handler.DatabseException;
import com.microopenai.blog.mapper.RightsMapper;
import com.microopenai.blog.middleware.ResponseResult;
import com.microopenai.blog.service.RightsService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@Api(tags = "权限管理")
public class RightsController extends BasicController{
    @Autowired
    private RightsMapper mapper;
    @Autowired
    private RightsService rightsService;
    @GetMapping("/rights/list")
    @ApiOperation("获取权限列表")
    public ResponseResult<Page<Rights>> getList(Integer index, Integer size, Integer roleId) {
        Page<Rights> list = rightsService.findList(index, size, roleId);
        return new ResponseResult<>(list);
    }
    @PostMapping("/rights")
    @ApiOperation("添加权限")
    public ResponseResult<Rights> add(@RequestBody Rights rights) {
        try {
            rightsService.insert(rights);
            return new ResponseResult("插入数据成功", rights);
        } catch (Exception e) {
            throw new DatabseException("插入数据失败");
        }
    }
    @PutMapping("/rights")
    @ApiOperation("编辑权限")
    public ResponseResult<Rights> edit(@RequestBody Rights rights) {
        int i = mapper.updateById(rights);
        if(i > 0) {
            return new ResponseResult("更新数据成功", rights);
        }
        throw new DatabseException("更新数据失败");
    }
    @DeleteMapping("/rights/{id}")
    @ApiOperation("删除权限")
    public ResponseResult<Rights> del(@PathVariable Integer id) {
        try {
            rightsService.deleteById(id);
            return new ResponseResult("删除成功");
        } catch (Exception e) {
            throw new DatabseException("删除失败");
        }
    }
    @GetMapping("/menu")
    @ApiOperation("根据角色查询权限菜单")
    public ResponseResult<Page<Rights>> findList(int roleId, int index, int size) {
        Page<Rights> list = rightsService.findByRoleId(roleId, index, size);
        return new ResponseResult<>("", list);
    }
}
