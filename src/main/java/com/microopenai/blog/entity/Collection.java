package com.microopenai.blog.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@ApiModel("收藏实体类")
@TableName("collection")
@Data
public class Collection extends BasicEntity {
    @ApiModelProperty(value = "名称")
    private String name;
    @ApiModelProperty(value = "描述")
    private String description;
    @ApiModelProperty(value = "链接")
    private String url;
    @ApiModelProperty(value = "图标")
    private String icon;
    @ApiModelProperty(value = "分类id")
    private Integer typeId;

    @ApiModelProperty(value = "分类名称", hidden = true)
    @TableField(exist = false)
    private String typeName;
}
