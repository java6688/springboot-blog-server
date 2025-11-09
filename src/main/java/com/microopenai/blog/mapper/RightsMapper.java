package com.microopenai.blog.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.microopenai.blog.entity.Rights;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface RightsMapper extends BaseMapper<Rights> {
    @Select("select r.* from role_rights\n" +
            "\tLEFT JOIN rights r ON r.id = role_rights.rights_id\n" +
            "\tWHERE role_id = #{roleId}")
    <E extends IPage<Rights>> E selectMyPage(E page, Integer roleId);
}
