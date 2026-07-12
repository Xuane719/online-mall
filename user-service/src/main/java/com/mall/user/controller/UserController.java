package com.mall.user.controller;

import com.mall.common.result.Result;
import com.mall.user.entity.User;
import com.mall.user.service.UserService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @Data
    public static class RegisterRequest {
        @NotBlank private String username;
        @NotBlank private String password;
    }

    @Data
    public static class LoginRequest {
        @NotBlank private String username;
        @NotBlank private String password;
    }

    @PostMapping("/register")
    public Result<User> register(@Valid @RequestBody RegisterRequest request) {
        User user = userService.register(
                request.getUsername(), request.getPassword());
        return Result.ok("注册成功", user);
    }

    @PostMapping("/login")
    public Result<String> login(@Valid @RequestBody LoginRequest request) {
        String token = userService.login(request.getUsername(), request.getPassword());
        return Result.ok("登录成功", token);
    }

    @GetMapping("/profile")
    public Result<User> getProfile(@RequestHeader("X-User-Id") Long userId) {
        return Result.ok(userService.getProfile(userId));
    }
}
