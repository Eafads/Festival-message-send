package com.festival.greeting.controller;

import com.festival.greeting.dto.template.CreateGreetingTemplateRequest;
import com.festival.greeting.dto.template.GreetingTemplateDTO;
import com.festival.greeting.dto.template.UpdateGreetingTemplateRequest;
import com.festival.greeting.entity.GreetingTemplate;
import com.festival.greeting.service.GreetingTemplateService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/v1/api/templates")
public class GreetingTemplateController {
    private final GreetingTemplateService greetingTemplateService;

    public GreetingTemplateController(GreetingTemplateService greetingTemplateService) {
        this.greetingTemplateService = greetingTemplateService;
    }

    @GetMapping
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<List<GreetingTemplateDTO>> getAllTemplates() {
        // In a real implementation, you would get the user ID from the security context
        Long userId = 1L; // Placeholder
        List<GreetingTemplate> templates = greetingTemplateService.getAllTemplates(userId);
        List<GreetingTemplateDTO> templateDTOs = templates.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(templateDTOs);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<GreetingTemplateDTO> getTemplateById(@PathVariable Long id) {
        return greetingTemplateService.getTemplateById(id)
                .map(this::convertToDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<GreetingTemplateDTO> createTemplate(@Valid @RequestBody CreateGreetingTemplateRequest createTemplateRequest) {
        // In a real implementation, you would get the user ID from the security context
        Long userId = 1L; // Placeholder
        GreetingTemplate template = new GreetingTemplate(
                createTemplateRequest.getName(),
                createTemplateRequest.getContent(),
                createTemplateRequest.getStyleType(),
                createTemplateRequest.getCategory(),
                createTemplateRequest.getHolidayId(),
                createTemplateRequest.getIsActive(),
                createTemplateRequest.getLanguage(),
                createTemplateRequest.getIsPublic(),
                userId
        );
        
        GreetingTemplate createdTemplate = greetingTemplateService.createTemplate(template);
        return ResponseEntity.ok(convertToDTO(createdTemplate));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<GreetingTemplateDTO> updateTemplate(@PathVariable Long id, 
                                                             @Valid @RequestBody UpdateGreetingTemplateRequest updateTemplateRequest) {
        GreetingTemplate templateDetails = new GreetingTemplate();
        templateDetails.setName(updateTemplateRequest.getName());
        templateDetails.setContent(updateTemplateRequest.getContent());
        templateDetails.setStyleType(updateTemplateRequest.getStyleType());
        templateDetails.setCategory(updateTemplateRequest.getCategory());
        templateDetails.setHolidayId(updateTemplateRequest.getHolidayId());
        templateDetails.setIsActive(updateTemplateRequest.getIsActive());
        templateDetails.setLanguage(updateTemplateRequest.getLanguage());
        templateDetails.setIsPublic(updateTemplateRequest.getIsPublic());
        
        GreetingTemplate updatedTemplate = greetingTemplateService.updateTemplate(id, templateDetails);
        return ResponseEntity.ok(convertToDTO(updatedTemplate));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<Void> deleteTemplate(@PathVariable Long id) {
        greetingTemplateService.deleteTemplate(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/public")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<List<GreetingTemplateDTO>> getPublicTemplates() {
        List<GreetingTemplate> templates = greetingTemplateService.getPublicTemplates();
        List<GreetingTemplateDTO> templateDTOs = templates.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(templateDTOs);
    }

    @GetMapping("/holiday/{holidayId}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<List<GreetingTemplateDTO>> getTemplatesByHoliday(@PathVariable Long holidayId) {
        List<GreetingTemplate> templates = greetingTemplateService.getTemplatesByHoliday(holidayId);
        List<GreetingTemplateDTO> templateDTOs = templates.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(templateDTOs);
    }

    @GetMapping("/category/{category}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<List<GreetingTemplateDTO>> getTemplatesByCategory(@PathVariable String category) {
        List<GreetingTemplate> templates = greetingTemplateService.getTemplatesByCategory(category);
        List<GreetingTemplateDTO> templateDTOs = templates.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(templateDTOs);
    }

    @PostMapping("/{id}/usage")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<GreetingTemplateDTO> incrementUsageCount(@PathVariable Long id) {
        GreetingTemplate updatedTemplate = greetingTemplateService.incrementUsageCount(id);
        return ResponseEntity.ok(convertToDTO(updatedTemplate));
    }

    private GreetingTemplateDTO convertToDTO(GreetingTemplate template) {
        return new GreetingTemplateDTO(
                template.getId(),
                template.getName(),
                template.getContent(),
                template.getStyleType(),
                template.getCategory(),
                template.getHolidayId(),
                template.getIsActive(),
                template.getLanguage(),
                template.getIsPublic(),
                template.getUsageCount(),
                template.getCreatedBy()
        );
    }
}