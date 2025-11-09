package com.microopenai.blog.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.microopenai.blog.entity.ArticleContent;
import com.microopenai.blog.entity.Collection;
import org.apache.ibatis.annotations.*;

import java.io.Serializable;

@Mapper
public interface CollectionMapper extends BaseMapper<Collection> {
    @Select("select * from collection")
    @Results({
            @Result(column = "type_id", property = "typeId"
            ),
            @Result(column = "type_id", property = "typeName",
                    one = @One(select = "com.microopenai.blog.mapper.CollectionTypeMapper.selectNameById")
            ),
    })
    @Override
    <E extends IPage<Collection>> E selectPage(E page, Wrapper<Collection> queryWrapper);
}
