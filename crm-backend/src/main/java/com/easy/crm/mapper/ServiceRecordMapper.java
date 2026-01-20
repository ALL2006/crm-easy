package com.easy.crm.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.easy.crm.entity.ServiceRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface ServiceRecordMapper extends BaseMapper<ServiceRecord> {

    @Select("SELECT s.*, c.customer_name, u.real_name as service_user_name " +
            "FROM crm_service_record s " +
            "LEFT JOIN crm_customer c ON s.customer_id = c.customer_id " +
            "LEFT JOIN crm_user u ON s.service_user_id = u.user_id " +
            "WHERE s.customer_id = #{customerId} AND s.deleted = 0 " +
            "ORDER BY s.create_time DESC")
    IPage<ServiceRecord> selectByCustomerId(Page<ServiceRecord> page, @Param("customerId") Integer customerId);

    @Select("<script>" +
            "SELECT s.*, c.customer_name, u.real_name as service_user_name " +
            "FROM crm_service_record s " +
            "LEFT JOIN crm_customer c ON s.customer_id = c.customer_id " +
            "LEFT JOIN crm_user u ON s.service_user_id = u.user_id " +
            "WHERE s.deleted = 0 " +
            "<if test='status != null'>" +
            "AND s.service_status = #{status} " +
            "</if>" +
            "ORDER BY s.create_time DESC" +
            "</script>")
    IPage<ServiceRecord> selectServicePage(Page<ServiceRecord> page, @Param("status") Integer status);
}
