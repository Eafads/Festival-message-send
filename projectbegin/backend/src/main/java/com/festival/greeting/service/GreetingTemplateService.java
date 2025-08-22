package com.festival.greeting.service;

import com.festival.greeting.entity.GreetingTemplate;

import java.util.List;
import java.util.Optional;

public interface GreetingTemplateService {
    List<GreetingTemplate> getAllTemplates(Long userId);
    Optional<GreetingTemplate> getTemplateById(Long id);
    GreetingTemplate createTemplate(GreetingTemplate template);
    GreetingTemplate updateTemplate(Long id, GreetingTemplate templateDetails);
    void deleteTemplate(Long id);
    List<GreetingTemplate> getPublicTemplates();
    List<GreetingTemplate> getTemplatesByHoliday(Long holidayId);
    List<GreetingTemplate> getTemplatesByCategory(String category);
    List<GreetingTemplate> getTemplatesByLanguage(String language);
    GreetingTemplate incrementUsageCount(Long id);
}