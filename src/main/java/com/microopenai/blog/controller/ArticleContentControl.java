package com.microopenai.blog.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.microopenai.blog.entity.ArticleContent;
import com.microopenai.blog.entity.Role;
import com.microopenai.blog.handler.DatabseException;
import com.microopenai.blog.mapper.ArticleContentMapper;
import com.microopenai.blog.middleware.ApiResponse;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@Api(tags = "文章内容管理")
public class ArticleContentControl extends BasicController {
    @Autowired
    private ArticleContentMapper mapper;
    @GetMapping("/article-content/list")
    @ApiOperation("获取文章内容列表")
    public ApiResponse<Page<ArticleContent>> getList(int index, int size) {
        Page<ArticleContent> objectPage = new Page<>(index, size);
        Page<ArticleContent> list = mapper.selectPage(objectPage, null);
        return new ApiResponse<>(list);
    }
    @PostMapping("/article-content")
    @ApiOperation("添加文章内容")
    public ApiResponse<ArticleContent> add(@RequestBody ArticleContent ArticleContent) {
        int i = mapper.insert(ArticleContent);
        if(i > 0) {
            return new ApiResponse(ArticleContent);
        }
        throw new DatabseException("插入数据失败");
    }
    @PutMapping("/article-content")
    @ApiOperation("编辑文章内容")
    public ApiResponse<Role> edit(@RequestBody ArticleContent ArticleContent) {
        int i = mapper.updateById(ArticleContent);
        if(i > 0) {
            return new ApiResponse(ArticleContent);
        }
        throw new DatabseException("更新数据失败");
    }
    @DeleteMapping("/article-content/{id}")
    @ApiOperation("删除文章内容")
    public ApiResponse<Role> del(@PathVariable int id) {
        int i = mapper.deleteById(id);
        if(i > 0) {
            return new ApiResponse("删除成功");
        }
        throw new DatabseException("删除失败");
    }
}
