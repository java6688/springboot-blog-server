package com.microopenai.blog.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;

@ApiModel("文章实体类")
@TableName("article")
@Data
public class Article extends BasicEntity {
    @ApiModelProperty(value = "标题")
    private String title;

    @ApiModelProperty(value = "描述")
    private String description;

    @ApiModelProperty(value = "创建时间")
    @TableField(update = "false")
    private LocalDateTime createTime;

    @ApiModelProperty(value = "发布时间")
    private LocalDateTime publishTime;

    @ApiModelProperty(value = "状态")
    private Integer state;

    @ApiModelProperty(value = "用户id")
    @TableField(update = "false")
    private Integer uid;

    @ApiModelProperty(value = "分类id")
    private Integer typeId;

    @ApiModelProperty(value = "封面")
    private String cover;

//    private int[] tags;
    @ApiModelProperty(value = "文章内容")
    @TableField(exist = false)
    private String content;

    @ApiModelProperty(value = "用户昵称", hidden = true)
    @TableField(exist = false)
    private String nickname;

    @ApiModelProperty(value = "用户名", hidden = true)
    @TableField(exist = false)
    private String username;

    @ApiModelProperty(value = "分类名称", hidden = true)
    @TableField(exist = false)
    private String typeName;

    @ApiModelProperty(value = "用户信息", hidden = true)
    @TableField(exist = false)
    @JsonIgnore
    private User user;

//    @ApiModelProperty(value = "文章分类信息", hidden = true)
//    @TableField(exist = false)
//    @JsonIgnore
//    private ArticleType articleType;


    public String getNickname() {
        if(user != null) {
            return user.getNickname();
        }
        return null;
    }

    public String getUsername() {
        if(user != null) {
            return user.getUsername();
        }
        return null;
    }
}
