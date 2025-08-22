package com.festival.greeting.security;

import com.festival.greeting.config.JwtConfig;
import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

/**
 * JWT工具类
 * 提供JWT令牌的生成、解析和验证功能
 */
@Component
public class JwtUtils {
    private static final Logger logger = LoggerFactory.getLogger(JwtUtils.class);

    private final JwtConfig jwtConfig;

    public JwtUtils(JwtConfig jwtConfig) {
        this.jwtConfig = jwtConfig;
    }

    /**
     * 生成JWT令牌
     * 
     * @param userId 用户ID
     * @return 生成的JWT令牌字符串
     */
    public String generateJwtToken(Long userId) {
        // 设置令牌签发时间和过期时间
        Date issueAt = new Date();
        Date expiration = new Date(issueAt.getTime() + jwtConfig.getExpiration());

        // 构建并返回JWT令牌
        return Jwts.builder()
                .setSubject(String.valueOf(userId))  // 设置用户ID为主题
                .setIssuedAt(issueAt)                // 设置签发时间
                .setExpiration(expiration)           // 设置过期时间
                .signWith(key(), SignatureAlgorithm.HS256)  // 使用HS256算法签名
                .compact();
    }

    /**
     * 获取令牌过期时间
     * 
     * @return 令牌过期时间（毫秒）
     */
    public long getExpiration() {
        return jwtConfig.getExpiration();
    }

    /**
     * 获取签名密钥
     * 
     * @return 用于签名的密钥
     */
    private Key key() {
        // 从配置中获取密钥并解码
        return Keys.hmacShaKeyFor(Decoders.BASE64.decode(jwtConfig.getSecret()));
    }

    /**
     * 从JWT令牌中提取用户ID
     * 
     * @param token JWT令牌
     * @return 用户ID
     */
    public String getUserIdFromJwtToken(String token) {
        // 解析JWT令牌并提取主题（用户ID）
        return Jwts.parserBuilder().setSigningKey(key()).build()
                .parseClaimsJws(token).getBody().getSubject();
    }

    /**
     * 验证JWT令牌的有效性
     * 
     * @param authToken 待验证的JWT令牌
     * @return true表示令牌有效，false表示令牌无效
     */
    public boolean validateJwtToken(String authToken) {
        try {
            // 尝试解析JWT令牌
            Jwts.parserBuilder().setSigningKey(key()).build().parse(authToken);
            return true;
        } catch (MalformedJwtException e) {
            logger.error("Invalid JWT token: {}", e.getMessage());
        } catch (ExpiredJwtException e) {
            logger.error("JWT token is expired: {}", e.getMessage());
        } catch (UnsupportedJwtException e) {
            logger.error("JWT token is unsupported: {}", e.getMessage());
        } catch (IllegalArgumentException e) {
            logger.error("JWT claims string is empty: {}", e.getMessage());
        }

        return false;
    }
}