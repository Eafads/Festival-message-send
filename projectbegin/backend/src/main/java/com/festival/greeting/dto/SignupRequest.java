package com.festival.greeting.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * 用户注册请求DTO
 * 用于接收用户注册时提交的用户名、邮箱和密码信息
 */
public class SignupRequest {
    /**
     * 用户名，不能为空，长度3-50个字符
     */
    @NotBlank
    @Size(min = 3, max = 50)
    private String username;

    /**
     * 邮箱地址，不能为空，最大长度100字符，必须符合邮箱格式
     */
    @NotBlank
    @Size(max = 100)
    @Email
    private String email;

    /**
     * 密码，不能为空，长度6-40个字符
     */
    @NotBlank
    @Size(min = 6, max = 40)
    private String password;

    // Getters and Setters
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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}