package com.festival.greeting.dto;

/**
 * 用户响应DTO
 * 用于返回用户基本信息，不包含敏感信息如密码
 */
public class UserResponse {
    /**
     * 用户ID
     */
    private Long id;
    
    /**
     * 用户名
     */
    private String username;
    
    /**
     * 用户邮箱
     */
    private String email;

    /**
     * 构造函数
     * 
     * @param id 用户ID
     * @param username 用户名
     * @param email 用户邮箱
     */
    public UserResponse(Long id, String username, String email) {
        this.id = id;
        this.username = username;
        this.email = email;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}