package com.microopenai.blog.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.microopenai.blog.entity.UserRole;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;
import java.util.Map;

@Mapper
public interface UserRoleMapper extends BaseMapper<UserRole> {
    @Select("SELECT\n" +
            "\tuser_role.user_id, user_role.role_id,\n" +
            "\trole.`name` role_name, role.role_key,\n" +
            "\trole_rights.rights_id,\n" +
            "\trights.`name` rights_name, rights.rights_key, rights.path, rights.parent_id \n" +
            "\tfrom \n" +
            "\t\tuser_role \n" +
            "\t\tLEFT JOIN role ON user_role.role_id = role.id\n" +
            "\t\tLEFT JOIN role_rights ON user_role.role_id = role_rights.role_id\n" +
            "\t\tLEFT JOIN rights ON rights.id = role_rights.rights_id\n" +
            "\tWHERE user_id = #{userId}\n" +
            "\tGROUP BY rights_name")
    List<UserRole> selectMenuByUserId(Integer userId);

    @Select("select role_id, rights_id, `name`, rights_key from role_rights\n" +
            "\tLEFT JOIN rights ON rights.id = role_rights.rights_id\n" +
            "\tWHERE role_id = #{roleId}")
    List<UserRole> selectMenuByRoleId(Integer roleId);

    @Select("select role_id from user_role where user_id = #{userId}")
    List<Integer> selectByUserId(Integer userId);

    @Delete("delete from user_role where user_id = #{userId}")
    int deleteByUserId(Integer userId);

    @Update("UPDATE user_role SET role_id = #{roleId} WHERE user_id = #{userId}")
    int updateByUserId(UserRole userRole);

    @Select("select * from user_role where user_id = #{userId}")
    UserRole selectUserRole(Integer userId);
}
