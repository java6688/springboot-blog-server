package com.microopenai.blog.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.microopenai.blog.entity.ArticleType;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface ArticleTypeMapper extends BaseMapper<ArticleType> {
    @Select("select name from article_type where id = #{id}")
    String selectNameById(int id);
}
