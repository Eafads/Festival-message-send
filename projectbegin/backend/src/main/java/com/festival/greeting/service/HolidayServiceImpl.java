package com.festival.greeting.service;

import com.festival.greeting.entity.Holiday;
import com.festival.greeting.repository.HolidayRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class HolidayServiceImpl implements HolidayService {
    private final HolidayRepository holidayRepository;

    public HolidayServiceImpl(HolidayRepository holidayRepository) {
        this.holidayRepository = holidayRepository;
    }

    @Override
    public List<Holiday> getAllHolidays() {
        return holidayRepository.findAll();
    }

    @Override
    public Optional<Holiday> getHolidayById(Long id) {
        return holidayRepository.findById(id);
    }

    @Override
    public Holiday createHoliday(Holiday holiday) {
        return holidayRepository.save(holiday);
    }

    @Override
    public Holiday updateHoliday(Long id, Holiday holidayDetails) {
        Holiday holiday = holidayRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Holiday not found with id: " + id));

        holiday.setName(holidayDetails.getName());
        holiday.setHolidayDate(holidayDetails.getHolidayDate());
        holiday.setHolidayType(holidayDetails.getHolidayType());
        holiday.setDescription(holidayDetails.getDescription());
        holiday.setIsRecurring(holidayDetails.getIsRecurring());

        return holidayRepository.save(holiday);
    }

    @Override
    public void deleteHoliday(Long id) {
        Holiday holiday = holidayRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Holiday not found with id: " + id));

        holidayRepository.delete(holiday);
    }

    @Override
    public List<Holiday> getHolidaysByType(String type) {
        return holidayRepository.findByHolidayType(type);
    }

    @Override
    public List<Holiday> getHolidaysByDateRange(LocalDate startDate, LocalDate endDate) {
        return holidayRepository.findByDateRange(startDate, endDate);
    }

    @Override
    public List<Holiday> getRecurringHolidays() {
        return holidayRepository.findByIsRecurringTrue();
    }

    @Override
    public List<Holiday> getHolidaysByDate(LocalDate date) {
        return holidayRepository.findByHolidayDate(date);
    }
}