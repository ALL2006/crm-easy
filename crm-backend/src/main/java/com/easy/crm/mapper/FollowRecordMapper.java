package com.easy.crm.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.easy.crm.entity.FollowRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface FollowRecordMapper extends BaseMapper<FollowRecord> {

    @Select("SELECT f.*, c.customer_name, u.real_name as follow_user_name " +
            "FROM crm_follow_record f " +
            "LEFT JOIN crm_customer c ON f.customer_id = c.customer_id " +
            "LEFT JOIN crm_user u ON f.follow_user_id = u.user_id " +
            "WHERE f.customer_id = #{customerId} AND f.deleted = 0 " +
            "ORDER BY f.create_time DESC")
    IPage<FollowRecord> selectByCustomerId(Page<FollowRecord> page, @Param("customerId") Integer customerId);

    @Select("<script>" +
            "SELECT f.*, c.customer_name, u.real_name as follow_user_name " +
            "FROM crm_follow_record f " +
            "LEFT JOIN crm_customer c ON f.customer_id = c.customer_id " +
            "LEFT JOIN crm_user u ON f.follow_user_id = u.user_id " +
            "WHERE f.deleted = 0 " +
            "<if test='userId != null'>" +
            "AND f.follow_user_id = #{userId} " +
            "</if>" +
            "<if test='status != null'>" +
            "AND f.follow_status = #{status} " +
            "</if>" +
            "ORDER BY f.create_time DESC" +
            "</script>")
    IPage<FollowRecord> selectFollowPage(Page<FollowRecord> page,
                                         @Param("userId") Integer userId,
                                         @Param("status") Integer status);
}
