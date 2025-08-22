package com.festival.greeting.controller;

import com.festival.greeting.dto.holiday.CreateHolidayRequest;
import com.festival.greeting.dto.holiday.HolidayDTO;
import com.festival.greeting.dto.holiday.UpdateHolidayRequest;
import com.festival.greeting.entity.Holiday;
import com.festival.greeting.service.HolidayService;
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

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/v1/api/holidays")
@Tag(name = "节日管理", description = "节日相关操作API")
public class HolidayController {
    private final HolidayService holidayService;

    public HolidayController(HolidayService holidayService) {
        this.holidayService = holidayService;
    }

    @GetMapping
    @Operation(summary = "获取所有节日", description = "获取系统中的所有节日列表")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "成功获取节日列表",
                content = @Content(mediaType = "application/json",
                        schema = @Schema(implementation = HolidayDTO.class))),
        @ApiResponse(responseCode = "500", description = "服务器内部错误")
    })
    public ResponseEntity<List<HolidayDTO>> getAllHolidays() {
        List<Holiday> holidays = holidayService.getAllHolidays();
        List<HolidayDTO> holidayDTOs = holidays.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(holidayDTOs);
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据ID获取节日", description = "根据节日ID获取特定节日的详细信息")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "成功获取节日信息",
                content = @Content(mediaType = "application/json",
                        schema = @Schema(implementation = HolidayDTO.class))),
        @ApiResponse(responseCode = "404", description = "节日未找到"),
        @ApiResponse(responseCode = "500", description = "服务器内部错误")
    })
    public ResponseEntity<HolidayDTO> getHolidayById(
            @Parameter(description = "节日ID", example = "1") 
            @PathVariable Long id) {
        return holidayService.getHolidayById(id)
                .map(this::convertToDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "创建新节日", description = "创建一个新的节日")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "节日创建成功",
                content = @Content(mediaType = "application/json",
                        schema = @Schema(implementation = HolidayDTO.class))),
        @ApiResponse(responseCode = "400", description = "请求参数错误"),
        @ApiResponse(responseCode = "500", description = "服务器内部错误")
    })
    public ResponseEntity<HolidayDTO> createHoliday(
            @Parameter(description = "节日创建请求") 
            @Valid @RequestBody CreateHolidayRequest createHolidayRequest) {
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
    @Operation(summary = "更新节日", description = "根据节日ID更新节日信息")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "节日更新成功",
                content = @Content(mediaType = "application/json",
                        schema = @Schema(implementation = HolidayDTO.class))),
        @ApiResponse(responseCode = "400", description = "请求参数错误"),
        @ApiResponse(responseCode = "404", description = "节日未找到"),
        @ApiResponse(responseCode = "500", description = "服务器内部错误")
    })
    public ResponseEntity<HolidayDTO> updateHoliday(
            @Parameter(description = "节日ID", example = "1") 
            @PathVariable Long id, 
            @Parameter(description = "节日更新请求") 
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
    @Operation(summary = "删除节日", description = "根据节日ID删除指定节日")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "节日删除成功"),
        @ApiResponse(responseCode = "404", description = "节日未找到"),
        @ApiResponse(responseCode = "500", description = "服务器内部错误")
    })
    public ResponseEntity<Void> deleteHoliday(
            @Parameter(description = "节日ID", example = "1") 
            @PathVariable Long id) {
        holidayService.deleteHoliday(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/type/{type}")
    @Operation(summary = "根据类型获取节日", description = "根据节日类型获取节日列表")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "成功获取节日列表",
                content = @Content(mediaType = "application/json",
                        schema = @Schema(implementation = HolidayDTO.class))),
        @ApiResponse(responseCode = "500", description = "服务器内部错误")
    })
    public ResponseEntity<List<HolidayDTO>> getHolidaysByType(
            @Parameter(description = "节日类型", example = "传统节日") 
            @PathVariable String type) {
        List<Holiday> holidays = holidayService.getHolidaysByType(type);
        List<HolidayDTO> holidayDTOs = holidays.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(holidayDTOs);
    }

    @GetMapping("/range")
    @Operation(summary = "根据日期范围获取节日", description = "根据起始和结束日期获取节日列表")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "成功获取节日列表",
                content = @Content(mediaType = "application/json",
                        schema = @Schema(implementation = HolidayDTO.class))),
        @ApiResponse(responseCode = "500", description = "服务器内部错误")
    })
    public ResponseEntity<List<HolidayDTO>> getHolidaysByDateRange(
            @Parameter(description = "起始日期", example = "2025-01-01") 
            @RequestParam("startDate") LocalDate startDate,
            @Parameter(description = "结束日期", example = "2025-12-31") 
            @RequestParam("endDate") LocalDate endDate) {
        List<Holiday> holidays = holidayService.getHolidaysByDateRange(startDate, endDate);
        List<HolidayDTO> holidayDTOs = holidays.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(holidayDTOs);
    }

    @GetMapping("/recurring")
    @Operation(summary = "获取循环节日", description = "获取所有循环节日列表")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "成功获取循环节日列表",
                content = @Content(mediaType = "application/json",
                        schema = @Schema(implementation = HolidayDTO.class))),
        @ApiResponse(responseCode = "500", description = "服务器内部错误")
    })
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