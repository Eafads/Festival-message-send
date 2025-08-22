package com.festival.greeting.dto.friend;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CreateFriendGroupRequest {
    @NotBlank
    @Size(max = 50)
    private String name;

    @Size(max = 200)
    private String description;

    @Size(max = 7)
    private String color;

    private Integer sortOrder;

    // Constructors
    public CreateFriendGroupRequest() {
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Integer getSortOrder() {
        return sortOrder;
    }

    public void setSortOrder(Integer sortOrder) {
        this.sortOrder = sortOrder;
    }
}