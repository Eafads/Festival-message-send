package com.festival.greeting.dto.friend;

public class FriendDTO {
    private Long id;
    private Long userId;
    private String nickname;
    private String email;
    private String phone;
    private String avatarUrl;
    private String notes;
    private Boolean isFavorite;
    private Long groupId;

    // Constructors
    public FriendDTO() {
    }

    public FriendDTO(Long id, Long userId, String nickname, String email, String phone, String avatarUrl, String notes, Boolean isFavorite, Long groupId) {
        this.id = id;
        this.userId = userId;
        this.nickname = nickname;
        this.email = email;
        this.phone = phone;
        this.avatarUrl = avatarUrl;
        this.notes = notes;
        this.isFavorite = isFavorite;
        this.groupId = groupId;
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

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAvatarUrl() {
        return avatarUrl;
    }

    public void setAvatarUrl(String avatarUrl) {
        this.avatarUrl = avatarUrl;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public Boolean getIsFavorite() {
        return isFavorite;
    }

    public void setIsFavorite(Boolean isFavorite) {
        this.isFavorite = isFavorite;
    }

    public Long getGroupId() {
        return groupId;
    }

    public void setGroupId(Long groupId) {
        this.groupId = groupId;
    }
}