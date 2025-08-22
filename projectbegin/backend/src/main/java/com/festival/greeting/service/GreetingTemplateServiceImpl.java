package com.festival.greeting.service;

import com.festival.greeting.entity.GreetingTemplate;
import com.festival.greeting.repository.GreetingTemplateRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GreetingTemplateServiceImpl implements GreetingTemplateService {
    private final GreetingTemplateRepository greetingTemplateRepository;

    public GreetingTemplateServiceImpl(GreetingTemplateRepository greetingTemplateRepository) {
        this.greetingTemplateRepository = greetingTemplateRepository;
    }

    @Override
    public List<GreetingTemplate> getAllTemplates(Long userId) {
        return greetingTemplateRepository.findByUserOrPublic(userId);
    }

    @Override
    public Optional<GreetingTemplate> getTemplateById(Long id) {
        return greetingTemplateRepository.findById(id);
    }

    @Override
    public GreetingTemplate createTemplate(GreetingTemplate template) {
        return greetingTemplateRepository.save(template);
    }

    @Override
    public GreetingTemplate updateTemplate(Long id, GreetingTemplate templateDetails) {
        GreetingTemplate template = greetingTemplateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Greeting template not found with id: " + id));

        template.setName(templateDetails.getName());
        template.setContent(templateDetails.getContent());
        template.setStyleType(templateDetails.getStyleType());
        template.setCategory(templateDetails.getCategory());
        template.setHolidayId(templateDetails.getHolidayId());
        template.setIsActive(templateDetails.getIsActive());
        template.setLanguage(templateDetails.getLanguage());
        template.setIsPublic(templateDetails.getIsPublic());

        return greetingTemplateRepository.save(template);
    }

    @Override
    public void deleteTemplate(Long id) {
        GreetingTemplate template = greetingTemplateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Greeting template not found with id: " + id));

        greetingTemplateRepository.delete(template);
    }

    @Override
    public List<GreetingTemplate> getPublicTemplates() {
        return greetingTemplateRepository.findByIsPublicTrue();
    }

    @Override
    public List<GreetingTemplate> getTemplatesByHoliday(Long holidayId) {
        return greetingTemplateRepository.findByHolidayId(holidayId);
    }

    @Override
    public List<GreetingTemplate> getTemplatesByCategory(String category) {
        return greetingTemplateRepository.findByCategory(category);
    }

    @Override
    public List<GreetingTemplate> getTemplatesByLanguage(String language) {
        return greetingTemplateRepository.findByLanguage(language);
    }

    @Override
    public GreetingTemplate incrementUsageCount(Long id) {
        GreetingTemplate template = greetingTemplateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Greeting template not found with id: " + id));

        template.setUsageCount(template.getUsageCount() + 1);
        return greetingTemplateRepository.save(template);
    }
}