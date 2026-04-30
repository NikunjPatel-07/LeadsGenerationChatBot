package com.leadsguru.chatbot.service.impl;

import com.leadsguru.chatbot.dto.DashboardStatsDto;
import com.leadsguru.chatbot.repository.*;
import com.leadsguru.chatbot.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

    private final UserRepository userRepository;
    private final LeadRepository leadRepository;
    private final ChatSessionRepository chatSessionRepository;
    private final ChatMessageRepository chatMessageRepository;
    private final FaqRepository faqRepository;

    @Override
    @Transactional(readOnly = true)
    public DashboardStatsDto getDashboardStats() {
        LocalDateTime startOfDay = LocalDateTime.now().with(LocalTime.MIN);

        long totalUsers = userRepository.count();
        long totalLeads = leadRepository.count();
        long totalChatSessions = chatSessionRepository.count();
        long totalMessages = chatMessageRepository.countAllMessages();
        long totalFaqs = faqRepository.count();
        long newLeadsToday = leadRepository.countTodayLeads(startOfDay);
        long chatSessionsToday = chatSessionRepository.countTodaySessions(startOfDay);

        double conversionRate = totalLeads > 0 && totalChatSessions > 0
                ? ((double) totalLeads / totalChatSessions) * 100
                : 0.0;

        return DashboardStatsDto.builder()
                .totalUsers(totalUsers)
                .totalLeads(totalLeads)
                .totalChatSessions(totalChatSessions)
                .totalMessages(totalMessages)
                .totalFaqs(totalFaqs)
                .newLeadsToday(newLeadsToday)
                .chatSessionsToday(chatSessionsToday)
                .conversionRate(Math.round(conversionRate * 100.0) / 100.0)
                .build();
    }
}
