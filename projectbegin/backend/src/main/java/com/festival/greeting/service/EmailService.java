package com.festival.greeting.service;

import com.festival.greeting.entity.EmailLog;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    private final JavaMailSender mailSender;
    private final EmailLogService emailLogService;

    public EmailService(JavaMailSender mailSender, EmailLogService emailLogService) {
        this.mailSender = mailSender;
        this.emailLogService = emailLogService;
    }

    public EmailLog sendEmail(String to, String subject, String content, Long userId, Long friendId, Long greetingId) {
        EmailLog emailLog = new EmailLog(userId, friendId, greetingId, subject, content, "pending");
        
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);
            
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(content, true);
            
            mailSender.send(message);
            
            // Update log status to sent
            emailLog.setStatus("sent");
            emailLog.setSentAt(java.time.LocalDateTime.now());
        } catch (MessagingException e) {
            // Update log status to failed
            emailLog.setStatus("failed");
            emailLog.setErrorMessage(e.getMessage());
        }
        
        return emailLogService.logEmail(emailLog);
    }
    
    public EmailLog retrySendEmail(Long emailLogId) {
        EmailLog emailLog = emailLogService.incrementRetryCount(emailLogId);
        
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);
            
            helper.setTo("recipient@example.com"); // In a real implementation, you would get this from the email log
            helper.setSubject(emailLog.getSubject());
            helper.setText(emailLog.getContent(), true);
            
            mailSender.send(message);
            
            // Update log status to sent
            emailLog = emailLogService.updateEmailLogStatus(emailLogId, "sent", null);
        } catch (MessagingException e) {
            // Update log status to failed
            emailLog = emailLogService.updateEmailLogStatus(emailLogId, "failed", e.getMessage());
        }
        
        return emailLog;
    }
}