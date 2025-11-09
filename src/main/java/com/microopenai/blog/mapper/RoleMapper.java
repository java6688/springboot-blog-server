package com.microopenai.blog.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.microopenai.blog.entity.ArticleContent;
import com.microopenai.blog.entity.Role;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface RoleMapper extends BaseMapper<Role> {
//    @Select("select * from role")
//    @Results({
//            @Result(column = "id", property = "id"),
//            @Result(column = "id", property = "rightsIds", many = @Many(
//                        select = "com.microopenai.blog.mapper.RoleRightsMapper.selectByRoleId"
//                    )
//            )
//    })
//    @Override
//    List<Role> selectList(Wrapper<Role> queryWrapper);
}
