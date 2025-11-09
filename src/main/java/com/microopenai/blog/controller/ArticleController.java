package com.microopenai.blog.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.microopenai.blog.domain.LoginUser;
import com.microopenai.blog.entity.*;
import com.microopenai.blog.handler.DatabseException;
import com.microopenai.blog.mapper.ArticleContentMapper;
import com.microopenai.blog.mapper.ArticleMapper;
import com.microopenai.blog.mapper.ArticleTypeMapper;
import com.microopenai.blog.middleware.ResponseResult;
import com.microopenai.blog.service.ArticleService;
import com.microopenai.blog.utils.LoginUserUtil;
import com.microopenai.blog.utils.RedisCache;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@Api(tags = "文章管理")
public class ArticleController extends BasicController {
    @Autowired
    private ArticleMapper mapper;
    @Autowired
    private ArticleService articleService;

    @GetMapping("/article/list")
    @ApiOperation("获取文章列表")
//    public ResponseResult<Page<Article>> getList(int index, int size) {
//        Page<Article> page = new Page<>(index, size);
//        Page<Article> list = mapper.selectPage(page, null);
//        return new ResponseResult<>(list);
//    }
    public ResponseResult<Page<Article>> getList(Integer index, Integer size, Integer state) {
        Page<Article> page = new Page<>(index, size);
        // QueryWrapper<Article> queryWrapper = new QueryWrapper<>();
        // queryWrapper.eq("state", state);
        Page<Article> list = mapper.selectcMyPage(page, state);
        return new ResponseResult<>(list);
    }
    @PostMapping("/article")
    @ApiOperation("添加文章")
    public ResponseResult<Article> add(@RequestBody Article article) {
        try {
            articleService.insert(article);
            return new ResponseResult("插入数据成功", article);
        } catch (Exception e) {
            throw new DatabseException("插入数据失败");
        }
    }
    @PutMapping("/article")
    @ApiOperation("编辑文章")
    public ResponseResult<Article> edit(@RequestBody Article article) {
        try {
            articleService.updateById(article);
            return new ResponseResult("更新数据成功", article);
        } catch (Exception e) {
            throw new DatabseException("更新数据失败");
        }
    }
    @DeleteMapping("/article/{id}")
    @ApiOperation("删除文章")
    public ResponseResult<Article> del(@PathVariable Integer id) {
        try {
            articleService.deleteById(id);
            return new ResponseResult("删除成功");
        } catch (Exception e) {
            throw new DatabseException("删除失败");
        }
    }

    @GetMapping("/article")
    @ApiOperation("获取文章信息")
    public ResponseResult<Article> getArticle(Integer id) {
        Article article = mapper.selectById(id);
        return new ResponseResult<>(article);
    }
}
