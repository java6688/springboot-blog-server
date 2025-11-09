package com.microopenai.blog.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.microopenai.blog.entity.RoleRights;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface RoleRightsMapper extends BaseMapper<RoleRights> {
    @Select("select rights_id from role_rights where role_id = #{roleId}")
    List<Integer> selectByRoleId(int roleId);

    @Delete("delete from role_rights where role_id = #{userId}")
    int deleteByRoleId(Integer roleId);
}
