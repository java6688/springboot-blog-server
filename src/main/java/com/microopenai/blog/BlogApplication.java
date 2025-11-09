package com.microopenai.blog;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@MapperScan("com.microopenai.blog.mapper")
@EnableTransactionManagement    // 开启事务回滚
//@ComponentScan(basePackages = {"com.microopenai.blog.service","com.microopenai.blog.controller"})
public class BlogApplication {

    public static void main(String[] args) {

//        System.out.println(RoleEnum.ROOT);
//        System.out.println(RoleEnum.ROOT.getLabel());
//        System.out.println(RoleEnum.ROOT.getValue());
//
//        System.out.println(RoleEnum.ADMIN);
//        System.out.println(RoleEnum.ADMIN.getLabel());
//        System.out.println(RoleEnum.ADMIN.getValue());
//
//        System.out.println(RoleEnum.NORMAL);
//        System.out.println(RoleEnum.NORMAL.getLabel());
//        System.out.println(RoleEnum.NORMAL.getValue());
//
//        System.out.println(RoleEnum.values());


        ConfigurableApplicationContext run = SpringApplication.run(BlogApplication.class, args);
        System.out.println("项目启动");
    }

}
