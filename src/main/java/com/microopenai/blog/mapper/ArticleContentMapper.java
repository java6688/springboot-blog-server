package com.microopenai.blog.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.microopenai.blog.entity.ArticleContent;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface ArticleContentMapper extends BaseMapper<ArticleContent> {
    @Select("select content from article_content where article_id = #{article_id}")
    String selectByArticleId(Integer article_id);
    @Update("UPDATE article_content SET content = #{content} WHERE article_id = #{article_id}")
    int updateByArticleId(Integer article_id, String content);

    @Delete("delete from article_content where article_id = #{articleId}")
    int deleteByArticleId(Integer articleId);
}
