package com.festival.greeting.dto;

/**
 * JWT响应DTO
 * 用于返回用户登录成功后的JWT令牌和用户信息
 */
public class JwtResponse {
    /**
     * JWT访问令牌
     */
    private String token;
    
    /**
     * 令牌类型，默认为"Bearer"
     */
    private String type = "Bearer";
    
    /**
     * 令牌过期时间（毫秒）
     */
    private Long expiresIn;
    
    /**
     * 用户信息
     */
    private UserResponse user;

    /**
     * 构造函数
     * 
     * @param accessToken JWT访问令牌
     * @param expiresIn 令牌过期时间
     * @param user 用户信息
     */
    public JwtResponse(String accessToken, Long expiresIn, UserResponse user) {
        this.token = accessToken;
        this.expiresIn = expiresIn;
        this.user = user;
    }

    // Getters and Setters
    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Long getExpiresIn() {
        return expiresIn;
    }

    public void setExpiresIn(Long expiresIn) {
        this.expiresIn = expiresIn;
    }

    public UserResponse getUser() {
        return user;
    }

    public void setUser(UserResponse user) {
        this.user = user;
    }
}