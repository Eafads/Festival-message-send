package com.festival.greeting.security;

import com.festival.greeting.config.JwtConfig;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest
@TestPropertySource(properties = {
    "app.jwt.secret=mySecretKey",
    "app.jwt.expiration=86400000"
})
public class JwtUtilsTest {

    private JwtUtils jwtUtils;
    private JwtConfig jwtConfig;

    @BeforeEach
    public void setUp() {
        jwtConfig = new JwtConfig();
        jwtConfig.setSecret("mySecretKey");
        jwtConfig.setExpiration(86400000L); // 24 hours
        jwtUtils = new JwtUtils(jwtConfig);
    }

    @Test
    public void testGenerateJwtToken() {
        String token = jwtUtils.generateJwtToken(1L);
        assertNotNull(token);
        assertFalse(token.isEmpty());
    }

    @Test
    public void testGetUserIdFromJwtToken() {
        String token = jwtUtils.generateJwtToken(1L);
        String userId = jwtUtils.getUserIdFromJwtToken(token);
        assertEquals("1", userId);
    }

    @Test
    public void testValidateJwtToken() {
        String token = jwtUtils.generateJwtToken(1L);
        assertTrue(jwtUtils.validateJwtToken(token));
    }

    @Test
    public void testValidateInvalidJwtToken() {
        String invalidToken = "invalid.token.string";
        assertFalse(jwtUtils.validateJwtToken(invalidToken));
    }
}