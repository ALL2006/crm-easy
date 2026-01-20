package com.easy.crm.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.easy.crm.entity.*;
import com.easy.crm.mapper.*;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;

@Service
public class StatisticsService {

    @Resource
    private CustomerMapper customerMapper;

    @Resource
    private FollowRecordMapper followRecordMapper;

    @Resource
    private ServiceRecordMapper serviceRecordMapper;

    @Resource
    private SalesFunnelMapper salesFunnelMapper;

    public Map<String, Object> getOverview() {
        Map<String, Object> overview = new HashMap<>();

        LambdaQueryWrapper<Customer> customerWrapper = new LambdaQueryWrapper<>();
        overview.put("totalCustomers", customerMapper.selectCount(customerWrapper));

        LambdaQueryWrapper<Customer> formalWrapper = new LambdaQueryWrapper<>();
        formalWrapper.eq(Customer::getStatus, 2);
        overview.put("formalCustomers", customerMapper.selectCount(formalWrapper));

        overview.put("totalFollows", followRecordMapper.selectCount(null));

        LambdaQueryWrapper<Customer> loyalWrapper = new LambdaQueryWrapper<>();
        loyalWrapper.eq(Customer::getGradeId, 3);
        overview.put("loyalCustomers", customerMapper.selectCount(loyalWrapper));

        return overview;
    }

    public List<Map<String, Object>> getCustomerTypeDistribution() {
        List<Map<String, Object>> result = new ArrayList<>();
        String[] types = {"潜在客户", "意向客户", "正式客户", "流失客户"};
        String[] colors = {"#9c27b0", "#2196f3", "#4caf50", "#f44336"};

        for (int i = 0; i < types.length; i++) {
            Map<String, Object> item = new HashMap<>();
            LambdaQueryWrapper<Customer> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(Customer::getStatus, i);
            long count = customerMapper.selectCount(wrapper);
            item.put("typeName", types[i]);
            item.put("count", count);
            item.put("color", colors[i]);
            result.add(item);
        }
        return result;
    }

    public List<Map<String, Object>> getSourceChannelDistribution() {
        List<Map<String, Object>> result = new ArrayList<>();
        String[] channels = {"网络推广", "广告投放", "转介绍", "自主开发", "合作伙伴"};
        String[] colors = {"#9c27b0", "#2196f3", "#00bcd4", "#4caf50", "#ff9800"};

        for (int i = 0; i < channels.length; i++) {
            Map<String, Object> item = new HashMap<>();
            LambdaQueryWrapper<Customer> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(Customer::getSourceChannel, i);
            long count = customerMapper.selectCount(wrapper);
            item.put("channelName", channels[i]);
            item.put("count", count);
            item.put("color", colors[i]);
            result.add(item);
        }
        return result;
    }

    public List<Map<String, Object>> getFollowStatusDistribution() {
        List<Map<String, Object>> result = new ArrayList<>();
        String[] statuses = {"初步接触", "需求确认", "方案报价", "谈判阶段", "已成交", "已失败"};
        String[] colors = {"#9c27b0", "#2196f3", "#00bcd4", "#ff9800", "#4caf50", "#f44336"};

        for (int i = 0; i < statuses.length; i++) {
            Map<String, Object> item = new HashMap<>();
            LambdaQueryWrapper<FollowRecord> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(FollowRecord::getFollowStatus, i);
            long count = followRecordMapper.selectCount(wrapper);
            item.put("statusName", statuses[i]);
            item.put("count", count);
            item.put("color", colors[i]);
            result.add(item);
        }
        return result;
    }

    public List<Map<String, Object>> getSalesFunnelData() {
        List<Map<String, Object>> result = new ArrayList<>();
        String[] stages = {"初步接触", "需求确认", "方案报价", "谈判阶段", "已成交"};
        int[] probabilities = {10, 30, 50, 70, 100};
        String[] colors = {"#9c27b0", "#2196f3", "#00bcd4", "#ff9800", "#4caf50"};

        for (int i = 0; i < stages.length; i++) {
            Map<String, Object> item = new HashMap<>();
            LambdaQueryWrapper<SalesFunnel> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(SalesFunnel::getStage, i);
            long count = salesFunnelMapper.selectCount(wrapper);
            item.put("stageName", stages[i]);
            item.put("count", count);
            item.put("probability", probabilities[i]);
            item.put("color", colors[i]);
            result.add(item);
        }
        return result;
    }

    public Map<String, Object> getCustomerProfile(Integer customerId) {
        Map<String, Object> profile = new HashMap<>();
        Customer customer = customerMapper.selectById(customerId);

        if (customer != null) {
            profile.put("consumption", customer.getScoreConsumption() != null ? customer.getScoreConsumption() : 50);
            profile.put("activity", customer.getScoreActivity() != null ? customer.getScoreActivity() : 50);
            profile.put("loyalty", customer.getScoreLoyalty() != null ? customer.getScoreLoyalty() : 50);
            profile.put("potential", customer.getScorePotential() != null ? customer.getScorePotential() : 50);
            profile.put("satisfaction", customer.getScoreSatisfaction() != null ? customer.getScoreSatisfaction() : 50);
        }

        return profile;
    }

    public List<Map<String, Object>> getTodayReminders(Integer userId) {
        List<Map<String, Object>> result = new ArrayList<>();

        LambdaQueryWrapper<FollowRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(FollowRecord::getFollowUserId, userId);
        wrapper.eq(FollowRecord::getFollowStatus, 4);
        List<FollowRecord> records = followRecordMapper.selectList(wrapper);

        for (FollowRecord record : records) {
            Map<String, Object> item = new HashMap<>();
            item.put("type", "跟进提醒");
            item.put("content", "客户 " + record.getCustomerName() + " 需要跟进");
            item.put("time", record.getNextFollowTime());
            item.put("priority", "high");
            result.add(item);
        }

        return result;
    }

    public List<Map<String, Object>> getOverdueReminders(Integer userId) {
        List<Map<String, Object>> result = new ArrayList<>();

        LambdaQueryWrapper<FollowRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(FollowRecord::getFollowUserId, userId);
        wrapper.lt(FollowRecord::getNextFollowTime, new java.util.Date());
        wrapper.in(FollowRecord::getFollowStatus, 1, 2, 3);
        List<FollowRecord> records = followRecordMapper.selectList(wrapper);

        for (FollowRecord record : records) {
            Map<String, Object> item = new HashMap<>();
            item.put("type", "逾期提醒");
            item.put("content", "客户 " + record.getCustomerName() + " 跟进已逾期");
            item.put("time", record.getNextFollowTime());
            item.put("priority", "urgent");
            result.add(item);
        }

        return result;
    }
}
