package com.microopenai.blog.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.microopenai.blog.entity.CollectionType;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface CollectionTypeMapper extends BaseMapper<CollectionType> {
    @Select("select name from collection_type where id = #{id}")
    String selectNameById(int id);
}
