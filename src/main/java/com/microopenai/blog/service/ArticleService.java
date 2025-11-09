package com.microopenai.blog.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.microopenai.blog.entity.Article;
import com.microopenai.blog.entity.ArticleContent;
import com.microopenai.blog.mapper.ArticleContentMapper;
import com.microopenai.blog.mapper.ArticleMapper;
import com.microopenai.blog.states.ArticleStateEnum;
import com.microopenai.blog.utils.LoginUserUtil;
import com.mysql.jdbc.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class ArticleService {
    @Autowired
    private ArticleMapper articleMapper;
    @Autowired
    private ArticleContentMapper articleContentMapper;

    @Transactional(rollbackFor = Exception.class)
    public void insert(Article article) {
        Integer userId = new LoginUserUtil().getUser().getId();
        article.setUid(userId);
        article.setCreateTime(LocalDateTime.now());
        article.setPublishTime(null);
        article.setState(ArticleStateEnum.AUDIT.value());

        articleMapper.insert(article);
        ArticleContent articleContent = new ArticleContent();
        articleContent.setArticleId(article.getId());
        articleContent.setContent(article.getContent());
        articleContentMapper.insert(articleContent);
    }
    @Transactional(rollbackFor = Exception.class)
    public void updateById(Article article) {
        System.out.println(article.toString());
        Integer state = article.getState();
        if(state != null && state.equals(ArticleStateEnum.PUBLISHED.value())) {
            article.setPublishTime(LocalDateTime.now());
        }
        articleMapper.updateById(article);
        String content = article.getContent();
        if(!StringUtils.isNullOrEmpty(content)) {
            articleContentMapper.updateByArticleId(article.getId(), content);
        }
    }
    @Transactional(rollbackFor = Exception.class)
    public void deleteById(Integer articleId) {
        articleContentMapper.deleteByArticleId(articleId);
        articleMapper.deleteById(articleId);
    }
}
