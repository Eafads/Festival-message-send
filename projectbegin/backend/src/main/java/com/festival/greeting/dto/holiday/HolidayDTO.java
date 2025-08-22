package com.festival.greeting.dto.holiday;

import java.time.LocalDate;

public class HolidayDTO {
    private Long id;
    private String name;
    private LocalDate holidayDate;
    private String holidayType;
    private String description;
    private Boolean isRecurring;

    // Constructors
    public HolidayDTO() {
    }

    public HolidayDTO(Long id, String name, LocalDate holidayDate, String holidayType, String description, Boolean isRecurring) {
        this.id = id;
        this.name = name;
        this.holidayDate = holidayDate;
        this.holidayType = holidayType;
        this.description = description;
        this.isRecurring = isRecurring;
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

    public LocalDate getHolidayDate() {
        return holidayDate;
    }

    public void setHolidayDate(LocalDate holidayDate) {
        this.holidayDate = holidayDate;
    }

    public String getHolidayType() {
        return holidayType;
    }

    public void setHolidayType(String holidayType) {
        this.holidayType = holidayType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Boolean getIsRecurring() {
        return isRecurring;
    }

    public void setIsRecurring(Boolean isRecurring) {
        this.isRecurring = isRecurring;
    }
}