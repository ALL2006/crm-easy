package com.easy.crm.controller;

import com.easy.crm.service.StatisticsService;
import com.easy.crm.utils.JwtUtil;
import com.easy.crm.utils.Result;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/statistics")
public class StatisticsController {

    @Resource
    private StatisticsService statisticsService;

    @Resource
    private JwtUtil jwtUtil;

    @GetMapping("/overview")
    public Result<Map<String, Object>> getOverview() {
        return Result.success(statisticsService.getOverview());
    }

    @GetMapping("/customer-type")
    public Result<List<Map<String, Object>>> getCustomerTypeDistribution() {
        return Result.success(statisticsService.getCustomerTypeDistribution());
    }

    @GetMapping("/source-channel")
    public Result<List<Map<String, Object>>> getSourceChannelDistribution() {
        return Result.success(statisticsService.getSourceChannelDistribution());
    }

    @GetMapping("/follow-status")
    public Result<List<Map<String, Object>>> getFollowStatusDistribution() {
        return Result.success(statisticsService.getFollowStatusDistribution());
    }

    @GetMapping("/sales-funnel")
    public Result<List<Map<String, Object>>> getSalesFunnelData() {
        return Result.success(statisticsService.getSalesFunnelData());
    }

    @GetMapping("/customer-profile/{customerId}")
    public Result<Map<String, Object>> getCustomerProfile(@PathVariable Integer customerId) {
        return Result.success(statisticsService.getCustomerProfile(customerId));
    }

    @GetMapping("/today-reminders")
    public Result<List<Map<String, Object>>> getTodayReminders(HttpServletRequest request) {
        String token = request.getHeader("Authorization");
        Integer userId = jwtUtil.getUserIdFromToken(token.substring(7));
        return Result.success(statisticsService.getTodayReminders(userId));
    }

    @GetMapping("/overdue-reminders")
    public Result<List<Map<String, Object>>> getOverdueReminders(HttpServletRequest request) {
        String token = request.getHeader("Authorization");
        Integer userId = jwtUtil.getUserIdFromToken(token.substring(7));
        return Result.success(statisticsService.getOverdueReminders(userId));
    }
}
