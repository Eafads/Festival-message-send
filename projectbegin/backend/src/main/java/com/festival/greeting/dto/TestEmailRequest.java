package com.festival.greeting.dto;

import jakarta.validation.constraints.NotNull;

public class TestEmailRequest {
    @NotNull(message = "好友ID不能为空")
    private Long friendId;
    
    @NotNull(message = "模板ID不能为空")
    private Long templateId;
    
    private String subject;
    
    private String content;
    
    private Boolean isTest = true;
    
    // Getters and Setters
    public Long getFriendId() {
        return friendId;
    }
    
    public void setFriendId(Long friendId) {
        this.friendId = friendId;
    }
    
    public Long getTemplateId() {
        return templateId;
    }
    
    public void setTemplateId(Long templateId) {
        this.templateId = templateId;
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
    
    public Boolean getIsTest() {
        return isTest;
    }
    
    public void setIsTest(Boolean isTest) {
        this.isTest = isTest;
    }
}
