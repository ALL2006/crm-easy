package com.easy.crm.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.easy.crm.entity.Customer;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface CustomerMapper extends BaseMapper<Customer> {

    @Select("<script>" +
            "SELECT c.*, g.grade_name, u.real_name as owner_name " +
            "FROM crm_customer c " +
            "LEFT JOIN crm_customer_grade g ON c.grade_id = g.grade_id " +
            "LEFT JOIN crm_user u ON c.owner_id = u.user_id " +
            "WHERE c.deleted = 0 " +
            "<if test='keyword != null and keyword != \"\"'>" +
            "AND (c.customer_name LIKE CONCAT('%', #{keyword}, '%') " +
            "OR c.contact_person LIKE CONCAT('%', #{keyword}, '%') " +
            "OR c.phone LIKE CONCAT('%', #{keyword}, '%')) " +
            "</if>" +
            "<if test='customerType != null'>" +
            "AND c.customer_type = #{customerType} " +
            "</if>" +
            "<if test='sourceChannel != null'>" +
            "AND c.source_channel = #{sourceChannel} " +
            "</if>" +
            "<if test='status != null'>" +
            "AND c.status = #{status} " +
            "</if>" +
            "<if test='gradeId != null'>" +
            "AND c.grade_id = #{gradeId} " +
            "</if>" +
            "<if test='tagId != null'>" +
            "AND c.customer_id IN (SELECT customer_id FROM crm_customer_tag_relation WHERE tag_id = #{tagId} AND deleted = 0) " +
            "</if>" +
            "ORDER BY c.create_time DESC" +
            "</script>")
    IPage<Customer> selectCustomerPage(Page<Customer> page,
                                       @Param("keyword") String keyword,
                                       @Param("customerType") Integer customerType,
                                       @Param("sourceChannel") Integer sourceChannel,
                                       @Param("status") Integer status,
                                       @Param("gradeId") Integer gradeId,
                                       @Param("tagId") Integer tagId);

    @Select("SELECT tag_id FROM crm_customer_tag_relation WHERE customer_id = #{customerId} AND deleted = 0")
    List<Integer> selectTagIdsByCustomerId(@Param("customerId") Integer customerId);
}
