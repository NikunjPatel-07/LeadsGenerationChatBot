package com.leadsguru.chatbot.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DashboardStatsDto {

    private long totalUsers;
    private long totalLeads;
    private long totalChatSessions;
    private long totalMessages;
    private long totalFaqs;
    private long newLeadsToday;
    private long chatSessionsToday;
    private double conversionRate;
}
