package com.festival.greeting.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * JWT配置类
 * 从application.yml配置文件中读取JWT相关配置
 */
@Component
@ConfigurationProperties(prefix = "app.jwt")
public class JwtConfig {
    /**
     * JWT签名密钥
     */
    private String secret;
    
    /**
     * JWT令牌过期时间（毫秒）
     */
    private long expiration;

    // Getters and Setters
    public String getSecret() {
        return secret;
    }

    public void setSecret(String secret) {
        this.secret = secret;
    }

    public long getExpiration() {
        return expiration;
    }

    public void setExpiration(long expiration) {
        this.expiration = expiration;
    }
}