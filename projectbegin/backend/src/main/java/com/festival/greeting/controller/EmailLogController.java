package com.festival.greeting.controller;

import com.festival.greeting.dto.email.EmailLogDTO;
import com.festival.greeting.entity.EmailLog;
import com.festival.greeting.service.EmailLogService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/v1/api/email-logs")
@Tag(name = "邮件日志管理", description = "邮件发送日志相关操作API")
public class EmailLogController {
    private final EmailLogService emailLogService;

    public EmailLogController(EmailLogService emailLogService) {
        this.emailLogService = emailLogService;
    }

    @GetMapping
    @Operation(summary = "获取邮件日志列表", description = "根据状态或日期范围获取当前用户的邮件发送日志列表")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "成功获取邮件日志列表",
                content = @Content(mediaType = "application/json",
                        schema = @Schema(implementation = EmailLogDTO.class))),
        @ApiResponse(responseCode = "500", description = "服务器内部错误")
    })
    public ResponseEntity<List<EmailLogDTO>> getEmailLogs(
            @Parameter(description = "邮件发送状态", example = "SENT") 
            @RequestParam(required = false) String status,
            @Parameter(description = "起始日期", example = "2025-01-01T00:00:00") 
            @RequestParam(required = false) String startDate,
            @Parameter(description = "结束日期", example = "2025-12-31T23:59:59") 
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
    @Operation(summary = "根据ID获取邮件日志", description = "根据邮件日志ID获取特定日志的详细信息")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "成功获取邮件日志信息",
                content = @Content(mediaType = "application/json",
                        schema = @Schema(implementation = EmailLogDTO.class))),
        @ApiResponse(responseCode = "404", description = "邮件日志未找到"),
        @ApiResponse(responseCode = "500", description = "服务器内部错误")
    })
    public ResponseEntity<EmailLogDTO> getEmailLogById(
            @Parameter(description = "邮件日志ID", example = "1") 
            @PathVariable Long id) {
        return emailLogService.getEmailLogsByUser(1L).stream()
                .filter(log -> log.getId().equals(id))
                .findFirst()
                .map(this::convertToDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/retry")
    @Operation(summary = "重试发送邮件", description = "重新尝试发送指定的邮件")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "邮件重试发送成功",
                content = @Content(mediaType = "application/json",
                        schema = @Schema(implementation = EmailLogDTO.class))),
        @ApiResponse(responseCode = "404", description = "邮件日志未找到"),
        @ApiResponse(responseCode = "500", description = "服务器内部错误")
    })
    public ResponseEntity<EmailLogDTO> retrySendEmail(
            @Parameter(description = "邮件日志ID", example = "1") 
            @PathVariable Long id) {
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