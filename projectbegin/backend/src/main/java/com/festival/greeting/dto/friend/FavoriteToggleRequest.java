package com.festival.greeting.dto.friend;

public class FavoriteToggleRequest {
    private Boolean isFavorite;

    // Constructors
    public FavoriteToggleRequest() {
    }

    public FavoriteToggleRequest(Boolean isFavorite) {
        this.isFavorite = isFavorite;
    }

    // Getters and Setters
    public Boolean getIsFavorite() {
        return isFavorite;
    }

    public void setIsFavorite(Boolean isFavorite) {
        this.isFavorite = isFavorite;
    }
}