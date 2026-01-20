package com.easy.crm.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("crm_customer_grade")
public class CustomerGrade {

    @TableId(type = IdType.AUTO)
    private Integer gradeId;

    @TableField("grade_name")
    private String gradeName;

    @TableField("grade_level")
    private Integer gradeLevel;

    @TableField("min_amount")
    private BigDecimal minAmount;

    @TableField("max_amount")
    private BigDecimal maxAmount;

    @TableField("discount_rate")
    private BigDecimal discountRate;

    @TableField("privileges")
    private String privileges;

    @TableField("grade_color")
    private String gradeColor;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    @TableField("deleted")
    private Integer deleted;
}
