package com.leadsguru.chatbot.controller.api;

import com.leadsguru.chatbot.dto.ApiResponse;
import com.leadsguru.chatbot.dto.DashboardStatsDto;
import com.leadsguru.chatbot.entity.*;
import com.leadsguru.chatbot.repository.*;
import com.leadsguru.chatbot.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
@CrossOrigin
public class AdminController {

    private final DashboardService dashboardService;
    private final UserRepository userRepository;
    private final LeadRepository leadRepository;
    private final ContactMessageRepository contactMessageRepository;
    private final ChatSessionRepository chatSessionRepository;

    @GetMapping("/dashboard")
    public ResponseEntity<ApiResponse<DashboardStatsDto>> getDashboardStats() {
        return ResponseEntity.ok(ApiResponse.success(dashboardService.getDashboardStats()));
    }

    @GetMapping("/users")
    public ResponseEntity<ApiResponse<List<User>>> getAllUsers() {
        return ResponseEntity.ok(ApiResponse.success(userRepository.findAll()));
    }

    @GetMapping("/leads")
    public ResponseEntity<ApiResponse<List<Lead>>> getAllLeads() {
        return ResponseEntity.ok(ApiResponse.success(leadRepository.findAll()));
    }

    @GetMapping("/contacts")
    public ResponseEntity<ApiResponse<List<ContactMessage>>> getAllContacts() {
        return ResponseEntity.ok(ApiResponse.success(contactMessageRepository.findAll()));
    }

    @GetMapping("/sessions")
    public ResponseEntity<ApiResponse<List<ChatSession>>> getAllSessions() {
        return ResponseEntity.ok(ApiResponse.success(chatSessionRepository.findAll()));
    }
}
