package com.easy.crm.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("crm_customer_tag")
public class CustomerTag {

    @TableId(type = IdType.AUTO)
    private Integer tagId;

    @TableField("tag_name")
    private String tagName;

    @TableField("tag_color")
    private String tagColor;

    @TableField("tag_type")
    private Integer tagType;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    @TableField("deleted")
    private Integer deleted;
}
