package com.easy.crm.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("crm_service_record")
public class ServiceRecord {

    @TableId(type = IdType.AUTO)
    private Integer recordId;

    @TableField("customer_id")
    private Integer customerId;

    @TableField("service_type")
    private Integer serviceType;

    @TableField("service_content")
    private String serviceContent;

    @TableField("service_user_id")
    private Integer serviceUserId;

    @TableField("customer_feedback")
    private String customerFeedback;

    @TableField("satisfaction")
    private Integer satisfaction;

    @TableField("service_status")
    private Integer serviceStatus;

    @TableField("close_time")
    private LocalDateTime closeTime;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    @TableField("deleted")
    private Integer deleted;

    @TableField(exist = false)
    private String customerName;

    @TableField(exist = false)
    private String serviceUserName;

    @TableField(exist = false)
    private String serviceTypeName;
}
