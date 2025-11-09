package com.microopenai.blog.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.microopenai.blog.entity.CollectionType;
import com.microopenai.blog.entity.Role;
import com.microopenai.blog.handler.DatabseException;
import com.microopenai.blog.mapper.CollectionTypeMapper;
import com.microopenai.blog.middleware.ResponseResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@Api(tags = "收藏类型管理")
public class CollectionTypeController extends BasicController {
    @Autowired
    private CollectionTypeMapper mapper;
    @GetMapping("/collection-type/list")
    @ApiOperation("获取收藏类型列表")
    public ResponseResult<Page<CollectionType>> getList(Integer index, Integer size) {
        if(index == null || size == null) {
            // 获取全部数据
            index = 1;
            // 每页展示的记录数，设为一个较大的数
            size = Integer.MAX_VALUE;
        }
        Page<CollectionType> collectionTypePage = new Page<>(index, size);
        Page<CollectionType> list = mapper.selectPage(collectionTypePage, null);
        return new ResponseResult<>(list);
    }
    @PostMapping("/collection-type")
    @ApiOperation("添加收藏类型")
    public ResponseResult<CollectionType> add(@RequestBody CollectionType collectionType) {
        int i = mapper.insert(collectionType);
        if(i > 0) {
            return new ResponseResult("插入数据成功", collectionType);
        }
        throw new DatabseException("插入数据失败");
    }
    @PutMapping("/collection-type")
    @ApiOperation("编辑收藏类型")
    public ResponseResult<Role> edit(@RequestBody CollectionType collectionType) {
        int i = mapper.updateById(collectionType);
        if(i > 0) {
            return new ResponseResult("更新数据成功", collectionType);
        }
        throw new DatabseException("更新数据失败");
    }
    @DeleteMapping("/collection-type/{id}")
    @ApiOperation("删除收藏类型")
    public ResponseResult<Role> del(@PathVariable int id) {
        int i = mapper.deleteById(id);
        if(i > 0) {
            return new ResponseResult("删除成功");
        }
        throw new DatabseException("删除失败");
    }
}
