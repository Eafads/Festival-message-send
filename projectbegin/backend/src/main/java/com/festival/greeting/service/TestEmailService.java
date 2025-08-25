package com.festival.greeting.service;

import com.festival.greeting.dto.TestEmailRequest;
import com.festival.greeting.dto.TestEmailResponse;
import com.festival.greeting.entity.Friend;
import com.festival.greeting.entity.GreetingTemplate;
import com.festival.greeting.repository.FriendRepository;
import com.festival.greeting.repository.GreetingTemplateRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TestEmailService {
    
    private final EmailService emailService;
    private final FriendRepository friendRepository;
    private final GreetingTemplateRepository templateRepository;
    
    public TestEmailService(EmailService emailService, 
                          FriendRepository friendRepository, 
                          GreetingTemplateRepository templateRepository) {
        this.emailService = emailService;
        this.friendRepository = friendRepository;
        this.templateRepository = templateRepository;
    }
    
    public TestEmailResponse sendTestEmail(TestEmailRequest request) {
        TestEmailResponse response = new TestEmailResponse();
        List<TestEmailResponse.EmailResult> results = new ArrayList<>();
        
        try {
            // 获取好友信息
            Optional<Friend> friendOpt = friendRepository.findById(request.getFriendId());
            if (!friendOpt.isPresent()) {
                response.setSuccess(false);
                response.setMessage("好友不存在");
                return response;
            }
            
            Friend friend = friendOpt.get();
            
            // 获取模板信息
            Optional<GreetingTemplate> templateOpt = templateRepository.findById(request.getTemplateId());
            if (!templateOpt.isPresent()) {
                response.setSuccess(false);
                response.setMessage("模板不存在");
                return response;
            }
            
            GreetingTemplate template = templateOpt.get();
            
            // 检查好友是否有邮箱
            if (friend.getEmail() == null || friend.getEmail().trim().isEmpty()) {
                TestEmailResponse.EmailResult result = new TestEmailResponse.EmailResult();
                result.setFriendName(friend.getNickname());
                result.setSuccess(false);
                result.setErrorMessage("好友没有设置邮箱地址");
                results.add(result);
                
                response.setResults(results);
                response.setSuccess(false);
                response.setMessage("发送失败：好友没有邮箱地址");
                return response;
            }
            
            // 替换模板中的占位符
            String content = template.getContent().replace("{name}", friend.getNickname());
            
            // 发送邮件
            String subject = request.getSubject() != null ? request.getSubject() : "测试邮件 - 问候";
            
            // 这里使用一个默认的用户ID，在实际应用中应该从JWT token中获取
            Long userId = 1L;
            
            emailService.sendEmail(
                friend.getEmail(),
                subject,
                content,
                userId,
                friend.getId(),
                template.getId()
            );
            
            // 记录成功结果
            TestEmailResponse.EmailResult result = new TestEmailResponse.EmailResult();
            result.setFriendName(friend.getNickname());
            result.setSuccess(true);
            result.setEmail(friend.getEmail());
            results.add(result);
            
            response.setResults(results);
            response.setSuccess(true);
            response.setMessage("测试邮件发送成功");
            
        } catch (Exception e) {
            TestEmailResponse.EmailResult result = new TestEmailResponse.EmailResult();
            result.setSuccess(false);
            result.setErrorMessage("发送失败：" + e.getMessage());
            results.add(result);
            
            response.setResults(results);
            response.setSuccess(false);
            response.setMessage("发送失败：" + e.getMessage());
        }
        
        return response;
    }
    
    public TestEmailResponse sendBulkTestEmail(TestEmailRequest request) {
        TestEmailResponse response = new TestEmailResponse();
        List<TestEmailResponse.EmailResult> results = new ArrayList<>();
        
        // 这里可以实现批量发送逻辑
        // 暂时调用单个发送
        return sendTestEmail(request);
    }
}


