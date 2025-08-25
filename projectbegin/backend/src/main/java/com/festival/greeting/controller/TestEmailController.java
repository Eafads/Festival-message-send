package com.festival.greeting.controller;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import org.springframework.http.ResponseEntity;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.festival.greeting.dto.TestEmailRequest;
import com.festival.greeting.dto.TestEmailResponse;
import com.festival.greeting.service.TestEmailService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.mail.internet.MimeMessage;
import jakarta.validation.Valid;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/v1/api/email")
@Tag(name = "邮件测试", description = "邮件测试相关操作API")
public class TestEmailController {
    
    private final TestEmailService testEmailService;
    
    public TestEmailController(TestEmailService testEmailService) {
        this.testEmailService = testEmailService;
    }
    
    @PostMapping("/test-send")
    @Operation(summary = "发送测试邮件", description = "发送测试邮件到指定好友")
    public ResponseEntity<TestEmailResponse> sendTestEmail(@Valid @RequestBody TestEmailRequest request) {
        TestEmailResponse response = testEmailService.sendTestEmail(request);
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/test-send/bulk")
    @Operation(summary = "批量发送测试邮件", description = "批量发送测试邮件到多个好友")
    public ResponseEntity<TestEmailResponse> sendBulkTestEmail(@Valid @RequestBody TestEmailRequest request) {
        TestEmailResponse response = testEmailService.sendBulkTestEmail(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/test-smtp")
    @Operation(summary = "测试SMTP连接", description = "测试SMTP服务器连接是否正常")
    public ResponseEntity<Map<String, Object>> testSmtpConnection() {
        Map<String, Object> result = new HashMap<>();
        
        try {
            // 测试连接
            JavaMailSender mailSender = new JavaMailSenderImpl();
            JavaMailSenderImpl sender = (JavaMailSenderImpl) mailSender;
            
            sender.setHost("smtp.qq.com");
            sender.setPort(587);
            sender.setUsername("2220295204@qq.com");
            sender.setPassword("hqbpbxnfiyueebeh");
            
            Properties props = sender.getJavaMailProperties();
            props.put("mail.transport.protocol", "smtp");
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.starttls.enable", "true");
            props.put("mail.smtp.ssl.enable", "false");
            props.put("mail.debug", "true");
            
            // 测试连接
            sender.testConnection();
            
            result.put("success", true);
            result.put("message", "SMTP连接测试成功");
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "SMTP连接测试失败: " + e.getMessage());
            result.put("error", e.toString());
        }
        
        return ResponseEntity.ok(result);
    }

    @GetMapping("/test-smtp-step-by-step")
    @Operation(summary = "逐步测试SMTP", description = "逐步测试SMTP连接和认证")
    public ResponseEntity<Map<String, Object>> testSmtpStepByStep() {
        Map<String, Object> result = new HashMap<>();
        List<String> steps = new ArrayList<>();
        
        try {
            steps.add("1. 创建JavaMailSender实例");
            JavaMailSenderImpl sender = new JavaMailSenderImpl();
            
            steps.add("2. 设置SMTP配置");
            sender.setHost("smtp.qq.com");
            sender.setPort(587);
            sender.setUsername("2220295204@qq.com");
            sender.setPassword("你的新授权码"); // 替换为新授权码
            
            steps.add("3. 配置邮件属性");
            Properties props = sender.getJavaMailProperties();
            props.put("mail.transport.protocol", "smtp");
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.starttls.enable", "true");
            props.put("mail.smtp.ssl.enable", "false");
            props.put("mail.debug", "true");
            props.put("mail.smtp.timeout", "10000");
            props.put("mail.smtp.connectiontimeout", "10000");
            
            steps.add("4. 测试连接");
            sender.testConnection();
            steps.add("5. 连接测试成功");
            
            result.put("success", true);
            result.put("message", "SMTP逐步测试成功");
            result.put("steps", steps);
            
        } catch (Exception e) {
            steps.add("错误: " + e.getMessage());
            result.put("success", false);
            result.put("message", "SMTP逐步测试失败: " + e.getMessage());
            result.put("steps", steps);
            result.put("error", e.toString());
            
            // 打印详细错误信息
            System.err.println("SMTP测试失败详情:");
            e.printStackTrace();
        }
        
        return ResponseEntity.ok(result);
    }

    @PostMapping("/send-simple-test")
    @Operation(summary = "发送简单测试邮件", description = "发送一个简单的测试邮件")
    public ResponseEntity<Map<String, Object>> sendSimpleTestEmail(@RequestBody Map<String, String> request) {
        Map<String, Object> result = new HashMap<>();
        
        try {
            String toEmail = request.get("toEmail");
            if (toEmail == null || toEmail.trim().isEmpty()) {
                result.put("success", false);
                result.put("message", "收件人邮箱不能为空");
                return ResponseEntity.badRequest().body(result);
            }
            
            JavaMailSenderImpl sender = new JavaMailSenderImpl();
            sender.setHost("smtp.qq.com");
            sender.setPort(587);
            sender.setUsername("2220295204@qq.com");
            sender.setPassword("你的新授权码"); // 替换为新授权码
            
            Properties props = sender.getJavaMailProperties();
            props.put("mail.transport.protocol", "smtp");
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.starttls.enable", "true");
            props.put("mail.smtp.ssl.enable", "false");
            props.put("mail.debug", "true");
            
            MimeMessage message = sender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);
            
            helper.setTo(toEmail);
            helper.setSubject("测试邮件 - 节日问候助手");
            helper.setText("这是一封测试邮件，用于验证SMTP配置是否正确。\n\n发送时间: " + LocalDateTime.now());
            
            sender.send(message);
            
            result.put("success", true);
            result.put("message", "测试邮件发送成功");
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "测试邮件发送失败: " + e.getMessage());
            result.put("error", e.toString());
            
            System.err.println("邮件发送失败详情:");
            e.printStackTrace();
        }
        
        return ResponseEntity.ok(result);
    }

    @GetMapping("/test-smtp-ssl")
    @Operation(summary = "测试SSL SMTP连接", description = "强制使用SSL测试SMTP连接")
    public ResponseEntity<Map<String, Object>> testSmtpSsl() {
        Map<String, Object> result = new HashMap<>();
        
        try {
            JavaMailSenderImpl sender = new JavaMailSenderImpl();
            sender.setHost("smtp.qq.com");
            sender.setPort(465);  // 强制使用465端口
            sender.setUsername("2220295204@qq.com");
            sender.setPassword("nigpommcehbtdibc");
            
            Properties props = sender.getJavaMailProperties();
            props.put("mail.transport.protocol", "smtp");
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.ssl.enable", "true");
            props.put("mail.smtp.starttls.enable", "false");
            props.put("mail.smtp.socketFactory.port", "465");
            props.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
            props.put("mail.smtp.socketFactory.fallback", "false");
            props.put("mail.debug", "true");
            props.put("mail.smtp.timeout", "30000");
            props.put("mail.smtp.connectiontimeout", "30000");
            
            System.out.println("=== SSL SMTP配置信息 ===");
            System.out.println("Host: " + sender.getHost());
            System.out.println("Port: " + sender.getPort());
            System.out.println("Username: " + sender.getUsername());
            System.out.println("SSL enabled: " + props.getProperty("mail.smtp.ssl.enable"));
            
            // 测试连接
            sender.testConnection();
            
            result.put("success", true);
            result.put("message", "SSL SMTP连接测试成功");
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "SSL SMTP连接测试失败: " + e.getMessage());
            result.put("error", e.toString());
            
            System.err.println("SSL SMTP测试失败详情:");
            e.printStackTrace();
        }
        
        return ResponseEntity.ok(result);
    }
}
