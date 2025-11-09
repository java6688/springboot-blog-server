package com.microopenai.blog.DTO;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
public class RightsDTO {
    @ApiModelProperty("角色id")
    private Integer roleId;
    @ApiModelProperty("权限列表")
    private List<Integer> list;
}
