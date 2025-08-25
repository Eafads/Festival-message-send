package com.festival.greeting.dto;

import java.util.List;

public class TestEmailResponse {
    private boolean success;
    private String message;
    private List<EmailResult> results;
    
    public static class EmailResult {
        private String friendName;
        private String email;
        private boolean success;
        private String errorMessage;
        
        // Getters and Setters
        public String getFriendName() {
            return friendName;
        }
        
        public void setFriendName(String friendName) {
            this.friendName = friendName;
        }
        
        public String getEmail() {
            return email;
        }
        
        public void setEmail(String email) {
            this.email = email;
        }
        
        public boolean isSuccess() {
            return success;
        }
        
        public void setSuccess(boolean success) {
            this.success = success;
        }
        
        public String getErrorMessage() {
            return errorMessage;
        }
        
        public void setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
        }
    }
    
    // Getters and Setters
    public boolean isSuccess() {
        return success;
    }
    
    public void setSuccess(boolean success) {
        this.success = success;
    }
    
    public String getMessage() {
        return message;
    }
    
    public void setMessage(String message) {
        this.message = message;
    }
    
    public List<EmailResult> getResults() {
        return results;
    }
    
    public void setResults(List<EmailResult> results) {
        this.results = results;
    }
}

