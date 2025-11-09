package com.microopenai.blog.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDate;

@ApiModel("语录实体类")
@TableName("quotation")
@Data
public class Quotation extends BasicEntity {
    @ApiModelProperty(value = "作者")
    private String author;

    @ApiModelProperty(value = "引用")
    private String quote;

    @ApiModelProperty(value = "内容")
    private String content;

    @ApiModelProperty(value = "创建时间")
    private LocalDate createTime;

    @ApiModelProperty(value = "发布时间")
    private LocalDate publishTime;
}
