package com.festival.greeting.repository;

import com.festival.greeting.entity.Holiday;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface HolidayRepository extends JpaRepository<Holiday, Long> {
    List<Holiday> findByHolidayType(String holidayType);
    
    @Query("SELECT h FROM Holiday h WHERE MONTH(h.holidayDate) = :month AND DAY(h.holidayDate) = :day")
    List<Holiday> findByMonthAndDay(@Param("month") int month, @Param("day") int day);
    
    @Query("SELECT h FROM Holiday h WHERE h.holidayDate >= :startDate AND h.holidayDate <= :endDate")
    List<Holiday> findByDateRange(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);
    
    List<Holiday> findByIsRecurringTrue();
    
    List<Holiday> findByHolidayDate(LocalDate holidayDate);
}