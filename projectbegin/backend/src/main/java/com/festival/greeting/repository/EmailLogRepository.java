package com.festival.greeting.repository;

import com.festival.greeting.entity.EmailLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface EmailLogRepository extends JpaRepository<EmailLog, Long> {
    List<EmailLog> findByUserId(Long userId);
    
    List<EmailLog> findByUserIdAndStatus(Long userId, String status);
    
    @Query("SELECT e FROM EmailLog e WHERE e.userId = :userId AND e.createdAt BETWEEN :startDate AND :endDate")
    List<EmailLog> findByUserIdAndDateRange(@Param("userId") Long userId, 
                                           @Param("startDate") LocalDateTime startDate, 
                                           @Param("endDate") LocalDateTime endDate);
    
    List<EmailLog> findByStatus(String status);
}