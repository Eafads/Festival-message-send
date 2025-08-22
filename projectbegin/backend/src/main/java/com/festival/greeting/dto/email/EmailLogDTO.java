package com.festival.greeting.dto.email;

public class EmailLogDTO {
    private Long id;
    private Long userId;
    private Long friendId;
    private Long greetingId;
    private String subject;
    private String content;
    private String status;
    private String errorMessage;
    private java.time.LocalDateTime sentAt;
    private Integer retryCount;
    private java.time.LocalDateTime createdAt;

    // Constructors
    public EmailLogDTO() {
    }

    public EmailLogDTO(Long id, Long userId, Long friendId, Long greetingId, String subject, String content, String status, String errorMessage, java.time.LocalDateTime sentAt, Integer retryCount, java.time.LocalDateTime createdAt) {
        this.id = id;
        this.userId = userId;
        this.friendId = friendId;
        this.greetingId = greetingId;
        this.subject = subject;
        this.content = content;
        this.status = status;
        this.errorMessage = errorMessage;
        this.sentAt = sentAt;
        this.retryCount = retryCount;
        this.createdAt = createdAt;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getFriendId() {
        return friendId;
    }

    public void setFriendId(Long friendId) {
        this.friendId = friendId;
    }

    public Long getGreetingId() {
        return greetingId;
    }

    public void setGreetingId(Long greetingId) {
        this.greetingId = greetingId;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public java.time.LocalDateTime getSentAt() {
        return sentAt;
    }

    public void setSentAt(java.time.LocalDateTime sentAt) {
        this.sentAt = sentAt;
    }

    public Integer getRetryCount() {
        return retryCount;
    }

    public void setRetryCount(Integer retryCount) {
        this.retryCount = retryCount;
    }

    public java.time.LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(java.time.LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}