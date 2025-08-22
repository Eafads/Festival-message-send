package com.festival.greeting.service;

import com.festival.greeting.entity.EmailLog;

import java.time.LocalDateTime;
import java.util.List;

public interface EmailLogService {
    EmailLog logEmail(EmailLog emailLog);
    List<EmailLog> getEmailLogsByUser(Long userId);
    List<EmailLog> getEmailLogsByUserAndStatus(Long userId, String status);
    List<EmailLog> getEmailLogsByUserAndDateRange(Long userId, LocalDateTime startDate, LocalDateTime endDate);
    List<EmailLog> getEmailLogsByStatus(String status);
    EmailLog updateEmailLogStatus(Long id, String status, String errorMessage);
    EmailLog incrementRetryCount(Long id);
}