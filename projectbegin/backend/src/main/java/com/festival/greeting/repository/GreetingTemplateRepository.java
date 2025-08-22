package com.festival.greeting.repository;

import com.festival.greeting.entity.GreetingTemplate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GreetingTemplateRepository extends JpaRepository<GreetingTemplate, Long> {
    List<GreetingTemplate> findByCreatedBy(Long userId);
    
    List<GreetingTemplate> findByIsPublicTrue();
    
    List<GreetingTemplate> findByHolidayId(Long holidayId);
    
    List<GreetingTemplate> findByCategory(String category);
    
    @Query("SELECT gt FROM GreetingTemplate gt WHERE gt.createdBy = :userId OR gt.isPublic = true")
    List<GreetingTemplate> findByUserOrPublic(@Param("userId") Long userId);
    
    List<GreetingTemplate> findByLanguage(String language);
}