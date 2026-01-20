package com.easy.crm.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("crm_follow_record")
public class FollowRecord {

    @TableId(type = IdType.AUTO)
    private Integer recordId;

    @TableField("customer_id")
    private Integer customerId;

    @TableField("follow_type")
    private Integer followType;

    @TableField("follow_content")
    private String followContent;

    @TableField("customer_needs")
    private String customerNeeds;

    @TableField("next_plan")
    private String nextPlan;

    @TableField("follow_status")
    private Integer followStatus;

    @TableField("next_follow_time")
    private LocalDateTime nextFollowTime;

    @TableField("follow_user_id")
    private Integer followUserId;

    @TableField("attachments")
    private String attachments;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    @TableField("deleted")
    private Integer deleted;

    @TableField(exist = false)
    private String customerName;

    @TableField(exist = false)
    private String followUserName;

    @TableField(exist = false)
    private String followTypeName;

    @TableField(exist = false)
    private String statusName;
}
