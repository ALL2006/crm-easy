package com.easy.crm.service;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.easy.crm.entity.Customer;
import com.easy.crm.entity.CustomerGrade;
import com.easy.crm.entity.CustomerTagRelation;
import com.easy.crm.mapper.CustomerGradeMapper;
import com.easy.crm.mapper.CustomerMapper;
import com.easy.crm.mapper.CustomerTagRelationMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

@Service
public class CustomerService extends ServiceImpl<CustomerMapper, Customer> {

    @Resource
    private CustomerMapper customerMapper;

    @Resource
    private CustomerGradeMapper gradeMapper;

    @Resource
    private CustomerTagRelationMapper tagRelationMapper;

    public IPage<Customer> getCustomerPage(Integer pageNo, Integer pageSize, String keyword,
                                           Integer customerType, Integer sourceChannel,
                                           Integer status, Integer gradeId, Integer tagId) {
        Page<Customer> page = new Page<>(pageNo, pageSize);
        return customerMapper.selectCustomerPage(page, keyword, customerType,
                sourceChannel, status, gradeId, tagId);
    }

    public Customer getCustomerById(Integer customerId) {
        Customer customer = customerMapper.selectById(customerId);
        if (customer != null) {
            List<Integer> tagIds = customerMapper.selectTagIdsByCustomerId(customerId);
            customer.setTags(tagIds);
        }
        return customer;
    }

    @Transactional
    public boolean saveCustomer(Customer customer) {
        boolean result = saveOrUpdate(customer);
        if (result && customer.getTags() != null && !customer.getTags().isEmpty()) {
            LambdaQueryWrapper<CustomerTagRelation> deleteWrapper = new LambdaQueryWrapper<>();
            deleteWrapper.eq(CustomerTagRelation::getCustomerId, customer.getCustomerId());
            tagRelationMapper.delete(deleteWrapper);

            for (Integer tagId : customer.getTags()) {
                CustomerTagRelation relation = new CustomerTagRelation();
                relation.setCustomerId(customer.getCustomerId());
                relation.setTagId(tagId);
                tagRelationMapper.insert(relation);
            }
        }
        return result;
    }

    @Transactional
    public boolean deleteCustomer(Integer customerId) {
        LambdaQueryWrapper<CustomerTagRelation> deleteWrapper = new LambdaQueryWrapper<>();
        deleteWrapper.eq(CustomerTagRelation::getCustomerId, customerId);
        tagRelationMapper.delete(deleteWrapper);
        return removeById(customerId);
    }
}
