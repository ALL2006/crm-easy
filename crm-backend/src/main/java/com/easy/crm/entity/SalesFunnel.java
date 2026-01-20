package com.easy.crm.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("crm_sales_funnel")
public class SalesFunnel {

    @TableId(type = IdType.AUTO)
    private Integer funnelId;

    @TableField("customer_id")
    private Integer customerId;

    @TableField("stage")
    private Integer stage;

    @TableField("amount")
    private BigDecimal amount;

    @TableField("probability")
    private Integer probability;

    @TableField("expected_close_date")
    private LocalDateTime expectedCloseDate;

    @TableField("description")
    private String description;

    @TableField("owner_id")
    private Integer ownerId;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    @TableField("deleted")
    private Integer deleted;

    @TableField(exist = false)
    private String customerName;

    @TableField(exist = false)
    private String ownerName;

    @TableField(exist = false)
    private String stageName;
}
