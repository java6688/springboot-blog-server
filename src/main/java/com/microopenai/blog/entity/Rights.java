package com.microopenai.blog.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@ApiModel("权限实体类")
@TableName("rights")
@Data
public class Rights extends BasicEntity {
    @ApiModelProperty(value = "名称")
    private String name;
    @ApiModelProperty(value = "key值")
    private String rightsKey;
    @ApiModelProperty(value = "父级id")
    private Integer parentId;
    @ApiModelProperty(value = "页面路径")
    private String path;

    @ApiModelProperty(value = "子项集合")
    @TableField(exist = false)
    private List children = new ArrayList();
}
