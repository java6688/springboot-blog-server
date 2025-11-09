package com.microopenai.blog.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.microopenai.blog.entity.Banner;
import com.microopenai.blog.entity.Role;
import com.microopenai.blog.handler.DatabseException;
import com.microopenai.blog.mapper.BannerMapper;
import com.microopenai.blog.middleware.ResponseResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@Api(tags = "轮播图管理")
public class BannerController extends BasicController{
    @Autowired
    private BannerMapper mapper;

    @GetMapping("/banner/list")
    @ApiOperation("获取轮播图列表")
    public ResponseResult<Page<Banner>> getList(int index, int size) {
        Page<Banner> bannerPage = new Page<>(index, size);
        Page<Banner> list = mapper.selectPage(bannerPage, null);
        return new ResponseResult<>(list);
    }
    @PostMapping("/banner")
    @ApiOperation("添加轮播图")
    public ResponseResult<Banner> add(@RequestBody Banner banner) {
        int i = mapper.insert(banner);
        if(i > 0) {
            return new ResponseResult("插入数据成功", banner);
        }
        throw new DatabseException("插入数据失败");
    }
    @PutMapping("/banner")
    @ApiOperation("编辑轮播图")
    public ResponseResult<Role> edit(@RequestBody Banner banner) {
        int i = mapper.updateById(banner);
        if(i > 0) {
            return new ResponseResult("更新数据成功", banner);
        }
        throw new DatabseException("更新数据失败");
    }
    @DeleteMapping("/banner/{id}")
    @ApiOperation("删除轮播图")
    public ResponseResult<Role> del(@PathVariable int id) {
        int i = mapper.deleteById(id);
        if(i > 0) {
            return new ResponseResult("删除成功");
        }
        throw new DatabseException("删除失败");
    }
}
