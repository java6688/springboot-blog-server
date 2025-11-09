package com.microopenai.blog.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@ApiModel("角色实体类")
@TableName("role")
@Data
public class Role extends BasicEntity {
    @ApiModelProperty(position = 1, value = "角色名称", required = true)
    private String name;

    @ApiModelProperty(position = 2, value = "角色值", required = true)
    private String roleKey;


//    @ApiModelProperty(value = "权限列表", hidden = true)
//    @TableField(exist = false)
////    @JsonIgnore
//    private List<Rights> rightsList;
}
