package com.festival.greeting.controller;

import com.festival.greeting.dto.holiday.CreateHolidayRequest;
import com.festival.greeting.dto.holiday.HolidayDTO;
import com.festival.greeting.dto.holiday.UpdateHolidayRequest;
import com.festival.greeting.entity.Holiday;
import com.festival.greeting.service.HolidayService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/v1/api/holidays")
public class HolidayController {
    private final HolidayService holidayService;

    public HolidayController(HolidayService holidayService) {
        this.holidayService = holidayService;
    }

    @GetMapping
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<List<HolidayDTO>> getAllHolidays() {
        List<Holiday> holidays = holidayService.getAllHolidays();
        List<HolidayDTO> holidayDTOs = holidays.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(holidayDTOs);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<HolidayDTO> getHolidayById(@PathVariable Long id) {
        return holidayService.getHolidayById(id)
                .map(this::convertToDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<HolidayDTO> createHoliday(@Valid @RequestBody CreateHolidayRequest createHolidayRequest) {
        Holiday holiday = new Holiday(
                createHolidayRequest.getName(),
                createHolidayRequest.getHolidayDate(),
                createHolidayRequest.getHolidayType(),
                createHolidayRequest.getDescription(),
                createHolidayRequest.getIsRecurring()
        );
        
        Holiday createdHoliday = holidayService.createHoliday(holiday);
        return ResponseEntity.ok(convertToDTO(createdHoliday));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<HolidayDTO> updateHoliday(@PathVariable Long id, 
                                                   @Valid @RequestBody UpdateHolidayRequest updateHolidayRequest) {
        Holiday holidayDetails = new Holiday(
                updateHolidayRequest.getName(),
                updateHolidayRequest.getHolidayDate(),
                updateHolidayRequest.getHolidayType(),
                updateHolidayRequest.getDescription(),
                updateHolidayRequest.getIsRecurring()
        );
        
        Holiday updatedHoliday = holidayService.updateHoliday(id, holidayDetails);
        return ResponseEntity.ok(convertToDTO(updatedHoliday));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<Void> deleteHoliday(@PathVariable Long id) {
        holidayService.deleteHoliday(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/type/{type}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<List<HolidayDTO>> getHolidaysByType(@PathVariable String type) {
        List<Holiday> holidays = holidayService.getHolidaysByType(type);
        List<HolidayDTO> holidayDTOs = holidays.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(holidayDTOs);
    }

    @GetMapping("/range")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<List<HolidayDTO>> getHolidaysByDateRange(
            @RequestParam("startDate") LocalDate startDate,
            @RequestParam("endDate") LocalDate endDate) {
        List<Holiday> holidays = holidayService.getHolidaysByDateRange(startDate, endDate);
        List<HolidayDTO> holidayDTOs = holidays.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(holidayDTOs);
    }

    @GetMapping("/recurring")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<List<HolidayDTO>> getRecurringHolidays() {
        List<Holiday> holidays = holidayService.getRecurringHolidays();
        List<HolidayDTO> holidayDTOs = holidays.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(holidayDTOs);
    }

    private HolidayDTO convertToDTO(Holiday holiday) {
        return new HolidayDTO(
                holiday.getId(),
                holiday.getName(),
                holiday.getHolidayDate(),
                holiday.getHolidayType(),
                holiday.getDescription(),
                holiday.getIsRecurring()
        );
    }
}