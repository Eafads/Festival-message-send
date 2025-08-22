package com.festival.greeting.controller;

import com.festival.greeting.dto.template.CreateGreetingTemplateRequest;
import com.festival.greeting.dto.template.GreetingTemplateDTO;
import com.festival.greeting.dto.template.UpdateGreetingTemplateRequest;
import com.festival.greeting.entity.GreetingTemplate;
import com.festival.greeting.service.GreetingTemplateService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/v1/api/templates")
@Tag(name = "问候模板管理", description = "问候模板相关操作API")
public class GreetingTemplateController {
    private final GreetingTemplateService greetingTemplateService;

    public GreetingTemplateController(GreetingTemplateService greetingTemplateService) {
        this.greetingTemplateService = greetingTemplateService;
    }

    @GetMapping
    @Operation(summary = "获取所有问候模板", description = "获取当前用户的所有问候模板列表")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "成功获取问候模板列表",
                content = @Content(mediaType = "application/json",
                        schema = @Schema(implementation = GreetingTemplateDTO.class))),
        @ApiResponse(responseCode = "500", description = "服务器内部错误")
    })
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
    @Operation(summary = "根据ID获取问候模板", description = "根据问候模板ID获取特定模板的详细信息")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "成功获取问候模板信息",
                content = @Content(mediaType = "application/json",
                        schema = @Schema(implementation = GreetingTemplateDTO.class))),
        @ApiResponse(responseCode = "404", description = "问候模板未找到"),
        @ApiResponse(responseCode = "500", description = "服务器内部错误")
    })
    public ResponseEntity<GreetingTemplateDTO> getTemplateById(
            @Parameter(description = "问候模板ID", example = "1") 
            @PathVariable Long id) {
        return greetingTemplateService.getTemplateById(id)
                .map(this::convertToDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "创建新问候模板", description = "创建一个新的问候模板")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "问候模板创建成功",
                content = @Content(mediaType = "application/json",
                        schema = @Schema(implementation = GreetingTemplateDTO.class))),
        @ApiResponse(responseCode = "400", description = "请求参数错误"),
        @ApiResponse(responseCode = "500", description = "服务器内部错误")
    })
    public ResponseEntity<GreetingTemplateDTO> createTemplate(
            @Parameter(description = "问候模板创建请求") 
            @Valid @RequestBody CreateGreetingTemplateRequest createTemplateRequest) {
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
    @Operation(summary = "更新问候模板", description = "根据问候模板ID更新模板信息")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "问候模板更新成功",
                content = @Content(mediaType = "application/json",
                        schema = @Schema(implementation = GreetingTemplateDTO.class))),
        @ApiResponse(responseCode = "400", description = "请求参数错误"),
        @ApiResponse(responseCode = "404", description = "问候模板未找到"),
        @ApiResponse(responseCode = "500", description = "服务器内部错误")
    })
    public ResponseEntity<GreetingTemplateDTO> updateTemplate(
            @Parameter(description = "问候模板ID", example = "1") 
            @PathVariable Long id, 
            @Parameter(description = "问候模板更新请求") 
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
    @Operation(summary = "删除问候模板", description = "根据问候模板ID删除指定模板")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "问候模板删除成功"),
        @ApiResponse(responseCode = "404", description = "问候模板未找到"),
        @ApiResponse(responseCode = "500", description = "服务器内部错误")
    })
    public ResponseEntity<Void> deleteTemplate(
            @Parameter(description = "问候模板ID", example = "1") 
            @PathVariable Long id) {
        greetingTemplateService.deleteTemplate(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/public")
    @Operation(summary = "获取公共问候模板", description = "获取所有公共问候模板列表")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "成功获取公共问候模板列表",
                content = @Content(mediaType = "application/json",
                        schema = @Schema(implementation = GreetingTemplateDTO.class))),
        @ApiResponse(responseCode = "500", description = "服务器内部错误")
    })
    public ResponseEntity<List<GreetingTemplateDTO>> getPublicTemplates() {
        List<GreetingTemplate> templates = greetingTemplateService.getPublicTemplates();
        List<GreetingTemplateDTO> templateDTOs = templates.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(templateDTOs);
    }

    @GetMapping("/holiday/{holidayId}")
    @Operation(summary = "根据节日获取问候模板", description = "根据节日ID获取相关问候模板列表")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "成功获取节日相关问候模板列表",
                content = @Content(mediaType = "application/json",
                        schema = @Schema(implementation = GreetingTemplateDTO.class))),
        @ApiResponse(responseCode = "500", description = "服务器内部错误")
    })
    public ResponseEntity<List<GreetingTemplateDTO>> getTemplatesByHoliday(
            @Parameter(description = "节日ID", example = "1") 
            @PathVariable Long holidayId) {
        List<GreetingTemplate> templates = greetingTemplateService.getTemplatesByHoliday(holidayId);
        List<GreetingTemplateDTO> templateDTOs = templates.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(templateDTOs);
    }

    @GetMapping("/category/{category}")
    @Operation(summary = "根据分类获取问候模板", description = "根据模板分类获取相关问候模板列表")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "成功获取分类相关问候模板列表",
                content = @Content(mediaType = "application/json",
                        schema = @Schema(implementation = GreetingTemplateDTO.class))),
        @ApiResponse(responseCode = "500", description = "服务器内部错误")
    })
    public ResponseEntity<List<GreetingTemplateDTO>> getTemplatesByCategory(
            @Parameter(description = "模板分类", example = "节日祝福") 
            @PathVariable String category) {
        List<GreetingTemplate> templates = greetingTemplateService.getTemplatesByCategory(category);
        List<GreetingTemplateDTO> templateDTOs = templates.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(templateDTOs);
    }

    @PostMapping("/{id}/usage")
    @Operation(summary = "增加模板使用次数", description = "增加指定问候模板的使用次数")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "模板使用次数增加成功",
                content = @Content(mediaType = "application/json",
                        schema = @Schema(implementation = GreetingTemplateDTO.class))),
        @ApiResponse(responseCode = "404", description = "问候模板未找到"),
        @ApiResponse(responseCode = "500", description = "服务器内部错误")
    })
    public ResponseEntity<GreetingTemplateDTO> incrementUsageCount(
            @Parameter(description = "问候模板ID", example = "1") 
            @PathVariable Long id) {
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