package com.leadsguru.chatbot.controller.api;

import com.leadsguru.chatbot.dto.ApiResponse;
import com.leadsguru.chatbot.dto.LeadCaptureDto;
import com.leadsguru.chatbot.entity.Lead;
import com.leadsguru.chatbot.service.LeadService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leads")
@RequiredArgsConstructor
@CrossOrigin
public class LeadController {

    private final LeadService leadService;

    @PostMapping("/capture")
    public ResponseEntity<ApiResponse<Lead>> captureLead(@Valid @RequestBody LeadCaptureDto dto) {
        Lead lead = leadService.captureLead(dto);
        return ResponseEntity.ok(ApiResponse.success("Lead captured successfully", lead));
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<List<Lead>>> getAllLeads() {
        return ResponseEntity.ok(ApiResponse.success(leadService.getAllLeads()));
    }

    @GetMapping("/status/{status}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<List<Lead>>> getLeadsByStatus(@PathVariable Lead.LeadStatus status) {
        return ResponseEntity.ok(ApiResponse.success(leadService.getLeadsByStatus(status)));
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Lead>> updateLeadStatus(
            @PathVariable Long id,
            @RequestParam Lead.LeadStatus status) {
        return ResponseEntity.ok(ApiResponse.success(leadService.updateLeadStatus(id, status)));
    }
}
