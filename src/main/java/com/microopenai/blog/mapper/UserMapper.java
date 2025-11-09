package com.microopenai.blog.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.microopenai.blog.entity.Article;
import com.microopenai.blog.entity.ArticleContent;
import com.microopenai.blog.entity.User;
import com.microopenai.blog.result.UserResult;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserMapper extends BaseMapper<User> {
    @Select("select * from user where id = #{id}")
    @Results({
            @Result(column = "id", property = "id"),
            @Result(column = "id", property = "roleType", one = @One(
                    select = "com.microopenai.blog.mapper.UserRoleMapper.selectByUserId"
            )
            )
    })
    User selectInfoById(Integer id);
//    @Select("select id, username, nickname, `status`, avatar, GROUP_CONCAT(role_id SEPARATOR ',') role_types\n" +
//            "\tfrom `user`\n" +
//            "\tLEFT JOIN user_role ON user_role.user_id = `user`.id\n" +
//            "\twhere username = #{username} GROUP BY username\n" +
//            "GROUP BY username")
    @Select("select * from user where username = #{username}")
    @Results({
            @Result(column = "id", property = "id"),
            @Result(column = "id", property = "roleType", one = @One(
                    select = "com.microopenai.blog.mapper.UserRoleMapper.selectByUserId"
            )
            )
    })
    <E extends IPage<User>> E selectMyPageByQuery(E page, @Param("username") String username);
    // 等价于以上sql语句
    @Select("select * from user")
    @Results({
            @Result(column = "id", property = "id"),
            @Result(column = "id", property = "roleType", one = @One(
                    select = "com.microopenai.blog.mapper.UserRoleMapper.selectByUserId"
            )
            )
    })
    <E extends IPage<User>> E selectMyPage(E page);

//    @Update("UPDATE user SET nickname = #{user.nickname}, avatar = #{user.avatar}, status = #{user.status}, password = #{user.password} WHERE id = #{user.id}")
//    int updateById(@Param("user") User user);
    //    @Select("select id, username, nickname, `status`, avatar, GROUP_CONCAT(role_id SEPARATOR ',') role_types\n" +
//            "\tfrom `user`\n" +
//            "\tLEFT JOIN user_role ON user_role.user_id = `user`.id\n" +
//            "GROUP BY username")
}
