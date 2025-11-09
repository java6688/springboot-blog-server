package com.microopenai.blog.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.microopenai.blog.entity.Collection;
import com.microopenai.blog.entity.Role;
import com.microopenai.blog.handler.DatabseException;
import com.microopenai.blog.mapper.CollectionMapper;
import com.microopenai.blog.middleware.ResponseResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@Api(tags = "收藏管理")
public class CollectionController extends BasicController {
    @Autowired
    private CollectionMapper mapper;
    @GetMapping("/collection/list")
    @ApiOperation("获取收藏列表")
    public ResponseResult<Page<Collection>> getList(int index, int size) {
        Page<Collection> CollectionPage = new Page<>(index, size);
        Page<Collection> list = mapper.selectPage(CollectionPage, null);
        return new ResponseResult<>(list);
    }
    @PostMapping("/collection")
    @ApiOperation("添加收藏")
    public ResponseResult<Collection> add(@RequestBody Collection collection) {
        int i = mapper.insert(collection);
        if(i > 0) {
            return new ResponseResult("插入数据成功", collection);
        }
        throw new DatabseException("插入数据失败");
    }
    @PutMapping("/collection")
    @ApiOperation("编辑收藏")
    public ResponseResult<Role> edit(@RequestBody Collection collection) {
        int i = mapper.updateById(collection);
        if(i > 0) {
            return new ResponseResult("更新数据成功", collection);
        }
        throw new DatabseException("更新数据失败");
    }
    @DeleteMapping("/collection/{id}")
    @ApiOperation("删除收藏")
    public ResponseResult<Role> del(@PathVariable int id) {
        int i = mapper.deleteById(id);
        if(i > 0) {
            return new ResponseResult("删除成功");
        }
        throw new DatabseException("删除失败");
    }
}
