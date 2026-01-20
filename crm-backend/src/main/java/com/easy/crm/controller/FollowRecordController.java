package com.easy.crm.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.easy.crm.entity.FollowRecord;
import com.easy.crm.service.FollowRecordService;
import com.easy.crm.utils.JwtUtil;
import com.easy.crm.utils.Result;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/follow")
public class FollowRecordController {

    @Resource
    private FollowRecordService followRecordService;

    @Resource
    private JwtUtil jwtUtil;

    @GetMapping("/page")
    public Result<IPage<FollowRecord>> getFollowPage(
            @RequestParam(defaultValue = "1") Integer pageNo,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) Integer customerId) {
        return Result.success(followRecordService.getFollowPage(pageNo, pageSize, customerId));
    }

    @GetMapping("/my-page")
    public Result<IPage<FollowRecord>> getMyFollowPage(
            @RequestParam(defaultValue = "1") Integer pageNo,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) Integer status,
            HttpServletRequest request) {
        String token = request.getHeader("Authorization");
        Integer userId = jwtUtil.getUserIdFromToken(token.substring(7));
        return Result.success(followRecordService.getMyFollowPage(pageNo, pageSize, userId, status));
    }

    @PostMapping
    public Result<?> saveFollowRecord(@RequestBody FollowRecord record) {
        return Result.success(followRecordService.saveFollowRecord(record));
    }

    @DeleteMapping("/{id}")
    public Result<?> deleteFollowRecord(@PathVariable Integer id) {
        return Result.success(followRecordService.removeById(id));
    }
}
