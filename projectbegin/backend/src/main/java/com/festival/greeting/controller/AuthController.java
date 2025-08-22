package com.festival.greeting.controller;

import com.festival.greeting.entity.User;
import com.festival.greeting.repository.UserRepository;
import com.festival.greeting.service.UserService;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/v1/api/auth")
public class AuthController {
    private final UserRepository userRepository;
    private final UserService userService;

    public AuthController(UserRepository userRepository, UserService userService) {
        this.userRepository = userRepository;
        this.userService = userService;
    }

    // 登录和注册功能已移除，因为应用现在是单用户模式
    // 所有API访问都不需要认证
}