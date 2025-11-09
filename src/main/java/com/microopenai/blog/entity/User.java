package com.microopenai.blog.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

@ApiModel("用户实体类")
@TableName("user")
@Data
public class User extends BasicEntity {
    @ApiModelProperty(position = 1, value = "用户名", required = true)
//    @TableField(update = "ignore")
    private String username;

    @ApiModelProperty(position = 2, value = "密码", required = true)
    private String password;

    @ApiModelProperty(value = "状态")
    private Integer status;

    @ApiModelProperty("昵称")
    private String nickname;

    @ApiModelProperty("头像")
    private String avatar;

//    @ApiModelProperty(value = "角色值")
//    @TableField(exist = false)
//    private List<Integer> roleTypes;

    @ApiModelProperty(value = "角色值")
    @TableField(exist = false)
    private Integer roleType;
}
