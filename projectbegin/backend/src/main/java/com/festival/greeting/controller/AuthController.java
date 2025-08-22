package com.festival.greeting.controller;

import com.festival.greeting.dto.JwtResponse;
import com.festival.greeting.dto.LoginRequest;
import com.festival.greeting.dto.SignupRequest;
import com.festival.greeting.dto.UserResponse;
import com.festival.greeting.entity.User;
import com.festival.greeting.repository.UserRepository;
import com.festival.greeting.security.JwtUtils;
import com.festival.greeting.security.UserDetailsImpl;
import com.festival.greeting.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/v1/api/auth")
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final PasswordEncoder encoder;
    private final JwtUtils jwtUtils;
    private final UserService userService;

    public AuthController(AuthenticationManager authenticationManager, UserRepository userRepository,
                          PasswordEncoder encoder, JwtUtils jwtUtils, UserService userService) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.encoder = encoder;
        this.jwtUtils = jwtUtils;
        this.userService = userService;
    }

    /**
     * 用户登录接口
     * 处理用户登录请求，验证用户凭据并生成JWT令牌
     * 
     * @param loginRequest 包含用户邮箱和密码的登录请求对象
     * @return ResponseEntity 包含JWT令牌和用户信息的响应
     */
    @PostMapping("/signin")
    public ResponseEntity<?> authenticateUser(@Valid @RequestBody LoginRequest loginRequest) {
        // 使用Spring Security的AuthenticationManager验证用户凭据
        Authentication authentication = authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword()));

        // 将认证信息存储到Security上下文中
        SecurityContextHolder.getContext().setAuthentication(authentication);
        
        // 获取认证后的用户详细信息
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        
        // 生成JWT令牌
        String jwt = jwtUtils.generateJwtToken(userDetails.getId());

        // 根据邮箱查找用户信息
        User user = userRepository.findByEmail(userDetails.getEmail()).orElseThrow(() -> new RuntimeException("User not found"));

        // 创建用户响应对象
        UserResponse userResponse = new UserResponse(user.getId(), user.getUsername(), user.getEmail());
        
        // 创建JWT响应对象
        JwtResponse response = new JwtResponse(jwt, jwtUtils.getExpiration(), userResponse);

        return ResponseEntity.ok(response);
    }

    /**
     * 用户注册接口
     * 处理新用户注册请求，创建用户账户
     * 
     * @param signUpRequest 包含用户名、邮箱和密码的注册请求对象
     * @return ResponseEntity 注册结果响应
     */
    @PostMapping("/signup")
    public ResponseEntity<?> registerUser(@Valid @RequestBody SignupRequest signUpRequest) {
        // 检查用户名是否已存在
        if (userRepository.existsByUsername(signUpRequest.getUsername())) {
            return ResponseEntity.badRequest().body("Error: Username is already taken!");
        }

        // 检查邮箱是否已被使用
        if (userRepository.existsByEmail(signUpRequest.getEmail())) {
            return ResponseEntity.badRequest().body("Error: Email is already in use!");
        }

        // 创建新用户账户
        User user = new User(signUpRequest.getUsername(), signUpRequest.getEmail(),
                encoder.encode(signUpRequest.getPassword()));

        // 保存用户到数据库
        userRepository.save(user);

        return ResponseEntity.ok("User registered successfully!");
    }
}