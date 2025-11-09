package com.microopenai.blog.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@ApiModel("文章内容实体类")
@TableName("article_content")
@Data
public class ArticleContent extends BasicEntity {
    @ApiModelProperty(value = "文章id")
    private Integer articleId;
    @ApiModelProperty(value = "文章内容")
    private String content;
}
