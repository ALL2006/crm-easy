package com.easy.crm.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.easy.crm.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}
