package com.easy.crm.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("crm_customer")
public class Customer {

    @TableId(type = IdType.AUTO)
    private Integer customerId;

    @TableField("customer_name")
    private String customerName;

    @TableField("contact_person")
    private String contactPerson;

    @TableField("phone")
    private String phone;

    @TableField("wechat")
    private String wechat;

    @TableField("email")
    private String email;

    @TableField("company_name")
    private String companyName;

    @TableField("industry")
    private String industry;

    @TableField("customer_type")
    private Integer customerType;

    @TableField("source_channel")
    private Integer sourceChannel;

    @TableField("region")
    private String region;

    @TableField("address")
    private String address;

    @TableField("grade_id")
    private Integer gradeId;

    @TableField("status")
    private Integer status;

    @TableField("owner_id")
    private Integer ownerId;

    @TableField("total_amount")
    private BigDecimal totalAmount;

    @TableField("follow_count")
    private Integer followCount;

    @TableField("last_follow_time")
    private LocalDateTime lastFollowTime;

    @TableField("archive_status")
    private Integer archiveStatus;

    @TableField("score_consumption")
    private Integer scoreConsumption;

    @TableField("score_activity")
    private Integer scoreActivity;

    @TableField("score_loyalty")
    private Integer scoreLoyalty;

    @TableField("score_potential")
    private Integer scorePotential;

    @TableField("score_satisfaction")
    private Integer scoreSatisfaction;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    @TableField("deleted")
    private Integer deleted;

    @TableField(exist = false)
    private String gradeName;

    @TableField(exist = false)
    private String ownerName;

    @TableField(exist = false)
    private String statusName;

    @TableField(exist = false)
    private String typeName;

    @TableField(exist = false)
    private String sourceName;

    @TableField(exist = false)
    private java.util.List<Integer> tags;
}
