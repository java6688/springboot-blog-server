package com.microopenai.blog.result;

import lombok.Data;

@Data
public class UserResult {
    private Integer id;
    private String username;
    private String nickname;
    private Integer status;
    private String avatar;
    private Integer roleType;
}
