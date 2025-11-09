package com.microopenai.blog.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.microopenai.blog.entity.Article;
import com.microopenai.blog.entity.ArticleContent;
import org.apache.ibatis.annotations.*;

import java.io.Serializable;
import java.util.List;

@Mapper
public interface ArticleMapper extends BaseMapper<Article> {
    @Select("select * from article where state = #{state} OR #{state} IS NULL")
    @Results({
            @Result(column = "id", property = "id"
            ),
            @Result(column = "type_id", property = "typeId"
            ),
            @Result(column = "id", property = "content", javaType = ArticleContent.class,
                one = @One(select = "com.microopenai.blog.mapper.ArticleContentMapper.selectByArticleId")
            ),
            @Result(column = "uid", property = "user",
                    one = @One(select = "com.microopenai.blog.mapper.UserMapper.selectById")
            ),
            @Result(column = "type_id", property = "typeName",
                    one = @One(select = "com.microopenai.blog.mapper.ArticleTypeMapper.selectNameById")
            ),
    })
    <E extends IPage<Article>> E selectcMyPage(E page, Integer state);

    @Select("select * from article where id = #{id}")
    @Results({
        @Result(column = "id", property = "id"),
        @Result(column = "type_id", property = "typeId"),
        @Result(column = "id", property = "content",
                one = @One(select = "com.microopenai.blog.mapper.ArticleContentMapper.selectByArticleId")
        ),
        @Result(column = "type_id", property = "typeName",
                one = @One(select = "com.microopenai.blog.mapper.ArticleTypeMapper.selectNameById")
        ),
    })
    @Override
    Article selectById(Serializable id);
}
