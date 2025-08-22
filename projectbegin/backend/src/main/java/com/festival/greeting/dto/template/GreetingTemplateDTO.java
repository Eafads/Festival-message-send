package com.festival.greeting.dto.template;

public class GreetingTemplateDTO {
    private Long id;
    private String name;
    private String content;
    private String styleType;
    private String category;
    private Long holidayId;
    private Boolean isActive;
    private String language;
    private Boolean isPublic;
    private Integer usageCount;
    private Long createdBy;

    // Constructors
    public GreetingTemplateDTO() {
    }

    public GreetingTemplateDTO(Long id, String name, String content, String styleType, String category, Long holidayId, Boolean isActive, String language, Boolean isPublic, Integer usageCount, Long createdBy) {
        this.id = id;
        this.name = name;
        this.content = content;
        this.styleType = styleType;
        this.category = category;
        this.holidayId = holidayId;
        this.isActive = isActive;
        this.language = language;
        this.isPublic = isPublic;
        this.usageCount = usageCount;
        this.createdBy = createdBy;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getStyleType() {
        return styleType;
    }

    public void setStyleType(String styleType) {
        this.styleType = styleType;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Long getHolidayId() {
        return holidayId;
    }

    public void setHolidayId(Long holidayId) {
        this.holidayId = holidayId;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public Boolean getIsPublic() {
        return isPublic;
    }

    public void setIsPublic(Boolean isPublic) {
        this.isPublic = isPublic;
    }

    public Integer getUsageCount() {
        return usageCount;
    }

    public void setUsageCount(Integer usageCount) {
        this.usageCount = usageCount;
    }

    public Long getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }
}