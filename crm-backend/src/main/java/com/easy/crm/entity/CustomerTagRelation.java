package com.easy.crm.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("crm_customer_tag_relation")
public class CustomerTagRelation {

    @TableId(type = IdType.AUTO)
    private Integer id;

    @TableField("customer_id")
    private Integer customerId;

    @TableField("tag_id")
    private Integer tagId;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField("deleted")
    private Integer deleted;
}
