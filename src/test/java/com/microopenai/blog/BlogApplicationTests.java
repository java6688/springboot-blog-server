package com.microopenai.blog;

import com.microopenai.blog.entity.UserRole;
import com.microopenai.blog.mapper.UserRoleMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest
class BlogApplicationTests {
    @Autowired
    UserRoleMapper userRoleMapper;
    @Test
    void contextLoads() {
        List<UserRole> userRoles = userRoleMapper.selectMenuByUserId(9);
        System.out.println(userRoles);
        ArrayList<String> rightsList = new ArrayList<>();
        for(UserRole data: userRoles) {
            rightsList.add(data.getRightsKey());
        }
        System.out.println("rightsList:");
        System.out.println(rightsList);
    }

}
