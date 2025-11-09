package com.microopenai.blog.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.microopenai.blog.entity.ArticleType;
import com.microopenai.blog.entity.Role;
import com.microopenai.blog.handler.DatabseException;
import com.microopenai.blog.mapper.ArticleTypeMapper;
import com.microopenai.blog.middleware.ResponseResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Api(tags = "文章类型管理")
public class ArticleTypeController extends BasicController {
   @Autowired
    private ArticleTypeMapper articleTypeMapper;
    @GetMapping("/article-type/list")
    @ApiOperation("获取文章类型列表")
    public ResponseResult<Page<ArticleType>> getList(Integer index, Integer size) {
        if(index == null || size == null) {
            // 获取全部数据
            index = 1;
            // 每页展示的记录数，设为一个较大的数
            size = Integer.MAX_VALUE;
        }
        Page<ArticleType> articleTypePage = new Page<>(index, size);
        Page<ArticleType> list = articleTypeMapper.selectPage(articleTypePage, null);
        return new ResponseResult<>(list);
    }
    @PostMapping("/article-type")
    @ApiOperation("添加文章类型")
    public ResponseResult<ArticleType> add(@RequestBody ArticleType articleType) {
        int i = articleTypeMapper.insert(articleType);
        if(i > 0) {
            return new ResponseResult("插入数据成功", articleType);
        }
        throw new DatabseException("插入数据失败");
    }
    @PutMapping("/article-type")
    @ApiOperation("编辑文章类型")
    public ResponseResult<Role> edit(@RequestBody ArticleType articleType) {
        int i = articleTypeMapper.updateById(articleType);
        if(i > 0) {
            return new ResponseResult("更新数据成功", articleType);
        }
        throw new DatabseException("更新数据失败");
    }
    @DeleteMapping("/article-type/{id}")
    @ApiOperation("删除文章类型")
    public ResponseResult<Role> del(@PathVariable int id) {
        int i = articleTypeMapper.deleteById(id);
        if(i > 0) {
            return new ResponseResult("删除成功");
        }
        throw new DatabseException("删除失败");
    }
}
