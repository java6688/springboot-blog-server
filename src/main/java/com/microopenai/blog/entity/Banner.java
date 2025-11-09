package com.microopenai.blog.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@ApiModel("轮播图实体类")
@TableName("banner")
@Data
public class Banner extends BasicEntity{
    @ApiModelProperty(value = "图片路径")
    private String imageUrl;

    @ApiModelProperty(value = "标题")
    private String title;

    @ApiModelProperty(value = "描述")
    private String description;

    @ApiModelProperty(value = "跳转路径")
    private String url;

}
