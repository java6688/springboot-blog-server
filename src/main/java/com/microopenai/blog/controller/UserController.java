package com.microopenai.blog.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.microopenai.blog.controller.BasicController;
import com.microopenai.blog.entity.Role;
import com.microopenai.blog.entity.User ;
import com.microopenai.blog.entity.UserRole;
import com.microopenai.blog.handler.DatabseException;
import com.microopenai.blog.mapper.UserMapper ;
import com.microopenai.blog.mapper.UserRoleMapper;
import com.microopenai.blog.middleware.ApiResponse;
import com.microopenai.blog.middleware.ResponseResult;
import com.microopenai.blog.result.UserResult;
import com.microopenai.blog.service.UserServise;
import com.microopenai.blog.utils.JwtUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@RestController
@Api(tags = "用户管理",description = "提供用户相关的Rest API")
public class UserController extends BasicController {
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private UserRoleMapper userRoleMapper;
    @Autowired
    private PasswordEncoder passwordEncoder;    // 注册时用来加密
    @Autowired
    private UserServise userServise;
    @GetMapping("/user")
    @ApiOperation("获取用户信息")
    public ResponseResult<User> getUser(Integer id) {
        User user = userMapper.selectInfoById(id);
        return new ResponseResult<>(user);
    }
    @PostMapping("/user")
    @ApiOperation("添加用户")
//    @ApiImplicitParams({
//            @ApiImplicitParam(name = "w", value = "用户名", required = true, dataType = "String", paramType = "query", defaultValue = ""),
//            @ApiImplicitParam(name = "age", value = "年龄", dataType = "int", paramType = "query", defaultValue = "")
//    })
    // 用户具有的权限才能调用接口
//    @PreAuthorize("hasAnyAuthority('add_user')")
    @PreAuthorize("@ex.hasAuthority('add_user')")
    public ResponseResult<User> addUser(@RequestBody User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        QueryWrapper<User> userQueryWrapper = new QueryWrapper<>();
        userQueryWrapper.eq("username", user.getUsername());
        User checkUser = userMapper.selectOne(userQueryWrapper);
        if(!Objects.isNull(checkUser)) {
            return new ResponseResult<>("用户已存在!");
        }
        try {
            userServise.insert(user);
            return new ResponseResult<>("添加用户成功！",user);
        } catch (Exception e) {
            throw new DatabseException("添加用户失败");
        }
    }
    @PutMapping("/user")
    @ApiOperation("更新用户(id必传，需要更新哪些字段传哪些)")
    public ResponseResult<User> updateUser(@RequestBody User user) {
        System.out.println(user);
        try {
            userServise.update(user);
            return new ResponseResult("更新用户成功！", user);
        } catch (Exception e) {
            throw new DatabseException("更新用户失败");
        }
    }
    @DeleteMapping("/user/{id}")
    @ApiOperation("删除用户")
    public ResponseResult<User> deleteUser(@PathVariable int id) {
        System.out.println(id);
        int i = userMapper.deleteById(id);
        if(i > 0) {
            return new ResponseResult("删除用户成功！");
        }
        throw new DatabseException("删除用户失败！");
//        return new ResponseResult(HttpStatus.INTERNAL_SERVER_ERROR.value(),"删除用户失败！");
    }
    // 分页查询
    @GetMapping("/user/list")
    @ApiOperation("获取用户列表")
    public ResponseResult<IPage<User>> findByPagqe(@RequestParam(required = true) int index, @RequestParam(required = true) int size, String username) {
        Page<User> userPage = new Page<>(index, size);
        Page list;
        if(username == null || username.isEmpty()) {
            list = userMapper.selectMyPage(userPage);
        } else {
            list = userMapper.selectMyPageByQuery(userPage ,username);
        }
        return new ResponseResult<>(list);
    }
}
