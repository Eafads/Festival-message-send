package com.festival.greeting.service;

import com.festival.greeting.entity.Friend;
import com.festival.greeting.entity.GreetingTemplate;
import com.festival.greeting.entity.Holiday;
import com.festival.greeting.entity.EmailLog;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ScheduledGreetingService {
    private final HolidayService holidayService;
    private final FriendService friendService;
    private final GreetingTemplateService templateService;
    private final EmailService emailService;

    public ScheduledGreetingService(HolidayService holidayService, FriendService friendService, 
                                  GreetingTemplateService templateService, EmailService emailService) {
        this.holidayService = holidayService;
        this.friendService = friendService;
        this.templateService = templateService;
        this.emailService = emailService;
    }

    /**
     * 每天检查是否有节日并发送问候邮件
     * cron表达式: 0 0 9 * * ? 表示每天上午9点执行
     */
    @Scheduled(cron = "0 0 9 * * ?")
    public void sendScheduledGreetings() {
        LocalDate today = LocalDate.now();
        
        // 查找今天的节日
        List<Holiday> holidays = holidayService.getHolidaysByDate(today);
        
        for (Holiday holiday : holidays) {
            // 获取所有好友
            List<Friend> friends = friendService.getAllFriends(1L); // 假设用户ID为1
            
            // 获取节日相关的问候模板
            List<GreetingTemplate> templates = templateService.getTemplatesByHoliday(holiday.getId());
            
            if (!templates.isEmpty()) {
                GreetingTemplate template = templates.get(0); // 使用第一个模板
                
                // 为每个好友发送问候邮件
                for (Friend friend : friends) {
                    sendGreetingEmail(friend, holiday, template);
                }
            }
        }
    }
    
    /**
     * 发送问候邮件
     */
    private void sendGreetingEmail(Friend friend, Holiday holiday, GreetingTemplate template) {
        try {
            // 替换模板中的变量
            String subject = replaceTemplateVariables(template.getName(), friend, holiday);
            String content = replaceTemplateVariables(template.getContent(), friend, holiday);
            
            // 发送邮件
            EmailLog emailLog = emailService.sendEmail(
                friend.getEmail(), 
                subject, 
                content, 
                1L, // 用户ID
                friend.getId(), 
                template.getId()
            );
            
            System.out.println("节日问候邮件已发送: " + friend.getNickname() + " - " + holiday.getName());
        } catch (Exception e) {
            System.err.println("发送节日问候邮件失败: " + friend.getNickname() + " - " + e.getMessage());
        }
    }
    
    /**
     * 替换模板中的变量
     */
    private String replaceTemplateVariables(String template, Friend friend, Holiday holiday) {
        if (template == null) return "";
        
        return template
            .replace("${friendName}", friend.getNickname())
            .replace("${holidayName}", holiday.getName())
            .replace("${holidayDate}", holiday.getHolidayDate().toString());
    }
}