package com.microopenai.blog.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class LoginUser {
    @ApiModelProperty(position = 1, value = "用户名", required = true)
    private String username;
    @ApiModelProperty(position = 2, value = "密码", required = true)
    private String password;
}
