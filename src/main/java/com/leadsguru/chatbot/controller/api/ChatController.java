package com.leadsguru.chatbot.controller.api;

import com.leadsguru.chatbot.dto.ApiResponse;
import com.leadsguru.chatbot.dto.ChatRequestDto;
import com.leadsguru.chatbot.dto.ChatResponseDto;
import com.leadsguru.chatbot.service.ChatbotService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
@CrossOrigin
public class ChatController {

    private final ChatbotService chatbotService;

    @PostMapping("/message")
    public ResponseEntity<ApiResponse<ChatResponseDto>> sendMessage(
            @Valid @RequestBody ChatRequestDto request,
            HttpServletRequest httpRequest) {

        String ipAddress = getClientIp(httpRequest);
        String userAgent = httpRequest.getHeader("User-Agent");

        ChatResponseDto response = chatbotService.processMessage(request, ipAddress, userAgent);
        return ResponseEntity.ok(ApiResponse.success("Message processed", response));
    }

    @GetMapping("/welcome")
    public ResponseEntity<ApiResponse<String>> getWelcomeMessage() {
        return ResponseEntity.ok(ApiResponse.success(
                "Welcome to LeadsGuru! I'm your AI business assistant. How can I help you grow your online business today?"));
    }

    private String getClientIp(HttpServletRequest request) {
        String xfHeader = request.getHeader("X-Forwarded-For");
        if (xfHeader == null) {
            return request.getRemoteAddr();
        }
        return xfHeader.split(",")[0];
    }
}
