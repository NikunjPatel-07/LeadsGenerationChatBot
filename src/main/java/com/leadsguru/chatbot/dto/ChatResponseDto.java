package com.leadsguru.chatbot.dto;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChatResponseDto {

    private String message;
    private String sessionId;
    private String intent;
    private List<String> suggestedActions;
    private boolean containsCta;
    private String ctaText;
    private String ctaLink;
    private LocalDateTime timestamp;
}
