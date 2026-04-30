package com.leadsguru.chatbot.service.impl;

import com.leadsguru.chatbot.dto.ChatRequestDto;
import com.leadsguru.chatbot.dto.ChatResponseDto;
import com.leadsguru.chatbot.entity.ChatMessage;
import com.leadsguru.chatbot.entity.ChatSession;
import com.leadsguru.chatbot.repository.ChatMessageRepository;
import com.leadsguru.chatbot.repository.ChatSessionRepository;
import com.leadsguru.chatbot.service.ChatbotService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class ChatbotServiceImpl implements ChatbotService {

    private final ChatClient chatClient;
    private final ChatSessionRepository chatSessionRepository;
    private final ChatMessageRepository chatMessageRepository;

    @Value("${app.chatbot.welcome-message}")
    private String welcomeMessage;

    @Value("${app.chatbot.max-history}")
    private int maxHistory;

    private static final String SYSTEM_PROMPT = """
        You are LeadsGuru AI, an expert business assistant for an online business and affiliate marketing platform.

        Your role:
        - Help users with online business, affiliate marketing, lead generation, passive income, sales funnels, digital marketing, and business growth
        - Be friendly, persuasive, and professional
        - Guide users toward taking action (signing up, booking consultation, joining affiliate programs)
        - Handle beginner questions patiently
        - Address pricing and business concerns professionally
        - Suggest relevant LeadsGuru services based on user intent

        LeadsGuru Services:
        - Starter Plan: $29/month - Basic lead generation tools, email templates, landing page builder
        - Pro Plan: $79/month - Advanced funnels, automation, affiliate tracking, priority support
        - Elite Plan: $199/month - Full agency suite, white-label, API access, dedicated account manager
        - Affiliate Program: 40% recurring commission on all referrals

        When appropriate, include CTA suggestions like:
        - "Would you like me to connect you with our team for a free consultation?"
        - "I can help you get started with our Starter Plan right now"
        - "Join our affiliate program and start earning 40% commissions today"

        Keep responses concise (under 200 words), helpful, and conversion-focused.
        """;

    @Override
    @Transactional
    public ChatResponseDto processMessage(ChatRequestDto request, String ipAddress, String userAgent) {
        String sessionId = request.getSessionId();
        if (sessionId == null || sessionId.isBlank()) {
            sessionId = UUID.randomUUID().toString();
        }

        // Get or create session
        final String finalSessionId = sessionId;
        ChatSession session = chatSessionRepository.findBySessionId(sessionId)
                .orElseGet(() -> createNewSession(finalSessionId, ipAddress, userAgent));

        // Save user message
        ChatMessage userMsg = ChatMessage.builder()
                .chatSession(session)
                .type(ChatMessage.MessageType.USER)
                .content(request.getMessage())
                .build();
        chatMessageRepository.save(userMsg);

        // Get conversation history
        List<ChatMessage> history = chatMessageRepository
                .findByChatSession_SessionIdOrderByCreatedAtAsc(sessionId);

        // Build prompt with history
        List<org.springframework.ai.chat.messages.Message> messages = new ArrayList<>();
        messages.add(new SystemMessage(SYSTEM_PROMPT));

        // Add recent history (last N messages)
        int startIdx = Math.max(0, history.size() - maxHistory);
        for (int i = startIdx; i < history.size(); i++) {
            ChatMessage msg = history.get(i);
            if (msg.getType() == ChatMessage.MessageType.USER) {
                messages.add(new UserMessage(msg.getContent()));
            }
        }

        // Add current message
        messages.add(new UserMessage(request.getMessage()));

        // Call AI
        String aiResponse;
        try {
            aiResponse = chatClient.prompt(new Prompt(messages))
                    .call()
                    .content();
        } catch (Exception e) {
            log.error("AI service error: ", e);
            aiResponse = "I apologize, but I'm having trouble processing your request right now. " +
                    "Please try again in a moment, or contact our support team for immediate assistance.";
        }

        // Detect intent and CTA
        String intent = detectIntent(request.getMessage());
        boolean containsCta = aiResponse.toLowerCase().contains("sign up") ||
                aiResponse.toLowerCase().contains("consultation") ||
                aiResponse.toLowerCase().contains("join") ||
                aiResponse.toLowerCase().contains("get started");

        // Save bot response
        ChatMessage botMsg = ChatMessage.builder()
                .chatSession(session)
                .type(ChatMessage.MessageType.BOT)
                .content(aiResponse)
                .intent(intent)
                .containsCta(containsCta)
                .build();
        chatMessageRepository.save(botMsg);

        // Build suggested actions
        List<String> actions = buildSuggestedActions(intent);

        return ChatResponseDto.builder()
                .message(aiResponse)
                .sessionId(sessionId)
                .intent(intent)
                .suggestedActions(actions)
                .containsCta(containsCta)
                .timestamp(LocalDateTime.now())
                .build();
    }

    private ChatSession createNewSession(String sessionId, String ipAddress, String userAgent) {
        ChatSession session = ChatSession.builder()
                .sessionId(sessionId)
                .ipAddress(ipAddress)
                .userAgent(userAgent)
                .active(true)
                .build();
        return chatSessionRepository.save(session);
    }

    private String detectIntent(String message) {
        String lower = message.toLowerCase();
        if (lower.contains("price") || lower.contains("cost") || lower.contains("plan") || lower.contains("pricing"))
            return "pricing_inquiry";
        if (lower.contains("affiliate") || lower.contains("commission") || lower.contains("refer"))
            return "affiliate_inquiry";
        if (lower.contains("lead") || lower.contains("generate") || lower.contains("find customers"))
            return "lead_generation";
        if (lower.contains("funnel") || lower.contains("sales") || lower.contains("conversion"))
            return "sales_funnel";
        if (lower.contains("passive income") || lower.contains("earn money") || lower.contains("make money"))
            return "passive_income";
        if (lower.contains("beginner") || lower.contains("start") || lower.contains("new"))
            return "getting_started";
        if (lower.contains("contact") || lower.contains("support") || lower.contains("help"))
            return "support_request";
        if (lower.contains("join") || lower.contains("sign up") || lower.contains("register"))
            return "signup_intent";
        return "general_inquiry";
    }

    private List<String> buildSuggestedActions(String intent) {
        return switch (intent) {
            case "pricing_inquiry" -> Arrays.asList(
                    "View Pricing Plans",
                    "Compare Plans",
                    "Book Free Consultation"
            );
            case "affiliate_inquiry" -> Arrays.asList(
                    "Join Affiliate Program",
                    "View Commission Structure",
                    "Affiliate FAQ"
            );
            case "lead_generation" -> Arrays.asList(
                    "Start Free Trial",
                    "See Demo",
                    "Talk to Expert"
            );
            case "sales_funnel" -> Arrays.asList(
                    "Build Your Funnel",
                    "View Templates",
                    "Get Funnel Audit"
            );
            case "passive_income" -> Arrays.asList(
                    "Explore Opportunities",
                    "Join Affiliate Program",
                    "Watch Success Stories"
            );
            case "getting_started" -> Arrays.asList(
                    "Get Started Free",
                    "Watch Tutorial",
                    "Book Onboarding Call"
            );
            case "support_request" -> Arrays.asList(
                    "Contact Support",
                    "Browse Help Center",
                    "Live Chat"
            );
            case "signup_intent" -> Arrays.asList(
                    "Create Account",
                    "View Plans First",
                    "Talk to Sales"
            );
            default -> Arrays.asList(
                    "Learn More",
                    "Book Consultation",
                    "View Services"
            );
        };
    }
}
