package com.festival.greeting.service;

import com.festival.greeting.entity.EmailLog;
import com.festival.greeting.repository.EmailLogRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EmailLogServiceImpl implements EmailLogService {
    private final EmailLogRepository emailLogRepository;

    public EmailLogServiceImpl(EmailLogRepository emailLogRepository) {
        this.emailLogRepository = emailLogRepository;
    }

    @Override
    public EmailLog logEmail(EmailLog emailLog) {
        return emailLogRepository.save(emailLog);
    }

    @Override
    public List<EmailLog> getEmailLogsByUser(Long userId) {
        return emailLogRepository.findByUserId(userId);
    }

    @Override
    public List<EmailLog> getEmailLogsByUserAndStatus(Long userId, String status) {
        return emailLogRepository.findByUserIdAndStatus(userId, status);
    }

    @Override
    public List<EmailLog> getEmailLogsByUserAndDateRange(Long userId, LocalDateTime startDate, LocalDateTime endDate) {
        return emailLogRepository.findByUserIdAndDateRange(userId, startDate, endDate);
    }

    @Override
    public List<EmailLog> getEmailLogsByStatus(String status) {
        return emailLogRepository.findByStatus(status);
    }

    @Override
    public EmailLog updateEmailLogStatus(Long id, String status, String errorMessage) {
        EmailLog emailLog = emailLogRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Email log not found with id: " + id));

        emailLog.setStatus(status);
        emailLog.setErrorMessage(errorMessage);
        if ("sent".equals(status)) {
            emailLog.setSentAt(LocalDateTime.now());
        }

        return emailLogRepository.save(emailLog);
    }

    @Override
    public EmailLog incrementRetryCount(Long id) {
        EmailLog emailLog = emailLogRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Email log not found with id: " + id));

        emailLog.setRetryCount(emailLog.getRetryCount() + 1);
        return emailLogRepository.save(emailLog);
    }
}