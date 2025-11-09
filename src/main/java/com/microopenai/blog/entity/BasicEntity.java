package com.microopenai.blog.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.io.Serializable;

// 自动生成get和set方法
@Data
// 这个注解可以用在类上，它会为类生成一个包含所有参数的全参构造方法。它会根据类中定义的所有非静态字段或属性，自动生成带有相应参数的构造函数。
/** 示例：
 * public class Person {
 *     private String name;
 *     private int age;
 *
 *     public Person(String name, int age) {
 *         this.name = name;
 *         this.age = age;
 *     }
 * }
 */
@AllArgsConstructor
// 使用@NoArgsConstructor注解后，会自动生成一个无参构造方法，相当于手动编写了以下代码：
/**
 * public class Person {
 *     private String name;
 *     private int age;
 *
 *     public Person() {
 *     }
 * }
 */
@NoArgsConstructor
public class BasicEntity implements Serializable {
//    @ApiModelProperty(hidden = true)
    @TableId(type = IdType.AUTO)
    @ApiModelProperty("id")
    private Integer id;
}
