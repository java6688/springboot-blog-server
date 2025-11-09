package com.microopenai.blog.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@ApiModel("用户角色关联实体类")
@TableName("user_role")
@Data
public class UserRole {
    @ApiModelProperty(value = "用户id")
    private Integer userId;

    @ApiModelProperty(value = "角色id")
    private Integer roleId;

    @ApiModelProperty(value = "角色名称", hidden = true)
    @TableField(exist = false)
    private String roleName;

    @ApiModelProperty(value = "角色key", hidden = true)
    @TableField(exist = false)
    private String roleKey;

    @ApiModelProperty(value = "角色key", hidden = true)
    @TableField(exist = false)
    private Integer rightsId;

    @ApiModelProperty(value = "权限名称", hidden = true)
    @TableField(exist = false)
    private String rightsName;

    @ApiModelProperty(value = "权限key", hidden = true)
    @TableField(exist = false)
    private String rightsKey;

    @ApiModelProperty(value = "页面路径", hidden = true)
    @TableField(exist = false)
    private String path;

    @ApiModelProperty(value = "父级id", hidden = true)
    @TableField(exist = false)
    private Integer parentId;

}
