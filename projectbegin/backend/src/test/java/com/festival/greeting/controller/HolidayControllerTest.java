package com.festival.greeting.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.festival.greeting.dto.holiday.CreateHolidayRequest;
import com.festival.greeting.entity.Holiday;
import com.festival.greeting.repository.HolidayRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class HolidayControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private HolidayRepository holidayRepository;

    @Test
    @WithMockUser(roles = "USER")
    public void testCreateHoliday() throws Exception {
        CreateHolidayRequest request = new CreateHolidayRequest();
        request.setName("春节");
        request.setHolidayDate(LocalDate.of(2025, 2, 10));
        request.setHolidayType("传统节日");
        request.setDescription("中国最重要的传统节日");
        request.setIsRecurring(true);

        mockMvc.perform(post("/v1/api/holidays")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("春节"))
                .andExpect(jsonPath("$.holidayType").value("传统节日"));
    }

    @Test
    @WithMockUser(roles = "USER")
    public void testGetAllHolidays() throws Exception {
        // Create a holiday for testing
        Holiday holiday = new Holiday();
        holiday.setName("中秋节");
        holiday.setHolidayDate(LocalDate.of(2025, 9, 29));
        holiday.setHolidayType("传统节日");
        holiday.setDescription("团圆的节日");
        holiday.setIsRecurring(true);
        holidayRepository.save(holiday);

        mockMvc.perform(get("/v1/api/holidays")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }
}