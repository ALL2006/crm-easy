package com.easy.crm.controller;

import com.easy.crm.dto.LoginRequest;
import com.easy.crm.entity.User;
import com.easy.crm.service.AuthService;
import com.easy.crm.utils.JwtUtil;
import com.easy.crm.utils.Result;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Resource
    private AuthService authService;

    @Resource
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public Result<?> login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }

    @GetMapping("/user-info")
    public Result<User> getUserInfo(@RequestHeader("Authorization") String token) {
        Integer userId = jwtUtil.getUserIdFromToken(token.substring(7));
        return authService.getUserInfo(userId);
    }
}
