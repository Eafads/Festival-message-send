package com.festival.greeting.service;

import com.festival.greeting.entity.Holiday;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface HolidayService {
    List<Holiday> getAllHolidays();
    Optional<Holiday> getHolidayById(Long id);
    Holiday createHoliday(Holiday holiday);
    Holiday updateHoliday(Long id, Holiday holiday);
    void deleteHoliday(Long id);
    List<Holiday> getHolidaysByType(String type);
    List<Holiday> getHolidaysByDateRange(LocalDate startDate, LocalDate endDate);
    List<Holiday> getRecurringHolidays();
    List<Holiday> getHolidaysByDate(LocalDate date);
}