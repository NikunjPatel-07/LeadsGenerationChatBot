package com.leadsguru.chatbot.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChatRequestDto {

    @NotBlank(message = "Message is required")
    @Size(max = 2000, message = "Message too long")
    private String message;

    private String sessionId;
    private String userName;
    private String userEmail;
}
