package com.festival.greeting.controller;

import com.festival.greeting.dto.email.EmailLogDTO;
import com.festival.greeting.entity.EmailLog;
import com.festival.greeting.service.EmailLogService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/v1/api/email-logs")
public class EmailLogController {
    private final EmailLogService emailLogService;

    public EmailLogController(EmailLogService emailLogService) {
        this.emailLogService = emailLogService;
    }

    @GetMapping
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<List<EmailLogDTO>> getEmailLogs(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate) {
        // In a real implementation, you would get the user ID from the security context
        Long userId = 1L; // Placeholder
        
        List<EmailLog> emailLogs;
        if (status != null && !status.isEmpty()) {
            emailLogs = emailLogService.getEmailLogsByUserAndStatus(userId, status);
        } else if (startDate != null && endDate != null) {
            LocalDateTime start = LocalDateTime.parse(startDate);
            LocalDateTime end = LocalDateTime.parse(endDate);
            emailLogs = emailLogService.getEmailLogsByUserAndDateRange(userId, start, end);
        } else {
            emailLogs = emailLogService.getEmailLogsByUser(userId);
        }
        
        List<EmailLogDTO> emailLogDTOs = emailLogs.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(emailLogDTOs);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<EmailLogDTO> getEmailLogById(@PathVariable Long id) {
        return emailLogService.getEmailLogsByUser(1L).stream()
                .filter(log -> log.getId().equals(id))
                .findFirst()
                .map(this::convertToDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/retry")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<EmailLogDTO> retrySendEmail(@PathVariable Long id) {
        // In a real implementation, you would have a service to retry sending emails
        // For now, we'll just return the existing log
        return emailLogService.getEmailLogsByUser(1L).stream()
                .filter(log -> log.getId().equals(id))
                .findFirst()
                .map(this::convertToDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    private EmailLogDTO convertToDTO(EmailLog emailLog) {
        return new EmailLogDTO(
                emailLog.getId(),
                emailLog.getUserId(),
                emailLog.getFriendId(),
                emailLog.getGreetingId(),
                emailLog.getSubject(),
                emailLog.getContent(),
                emailLog.getStatus(),
                emailLog.getErrorMessage(),
                emailLog.getSentAt(),
                emailLog.getRetryCount(),
                emailLog.getCreatedAt()
        );
    }
}