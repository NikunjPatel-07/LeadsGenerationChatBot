package com.leadsguru.chatbot.service;

import com.leadsguru.chatbot.dto.ChatRequestDto;
import com.leadsguru.chatbot.dto.ChatResponseDto;

public interface ChatbotService {
    ChatResponseDto processMessage(ChatRequestDto request, String ipAddress, String userAgent);
}
