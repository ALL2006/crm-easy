package com.easy.crm.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.easy.crm.entity.Customer;
import com.easy.crm.entity.FollowRecord;
import com.easy.crm.mapper.CustomerMapper;
import com.easy.crm.mapper.FollowRecordMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

@Service
public class FollowRecordService extends ServiceImpl<FollowRecordMapper, FollowRecord> {

    @Resource
    private FollowRecordMapper followRecordMapper;

    @Resource
    private CustomerMapper customerMapper;

    public IPage<FollowRecord> getFollowPage(Integer pageNo, Integer pageSize, Integer customerId) {
        Page<FollowRecord> page = new Page<>(pageNo, pageSize);
        if (customerId != null) {
            return followRecordMapper.selectByCustomerId(page, customerId);
        }
        return followRecordMapper.selectFollowPage(page, null, null);
    }

    public IPage<FollowRecord> getMyFollowPage(Integer pageNo, Integer pageSize, Integer userId, Integer status) {
        Page<FollowRecord> page = new Page<>(pageNo, pageSize);
        return followRecordMapper.selectFollowPage(page, userId, status);
    }

    @Transactional
    public boolean saveFollowRecord(FollowRecord record) {
        boolean result = saveOrUpdate(record);

        if (result && record.getCustomerId() != null) {
            Customer customer = customerMapper.selectById(record.getCustomerId());
            if (customer != null) {
                customer.setLastFollowTime(record.getCreateTime());
                customer.setFollowCount(customer.getFollowCount() + 1);
                customerMapper.updateById(customer);
            }
        }

        return result;
    }
}
