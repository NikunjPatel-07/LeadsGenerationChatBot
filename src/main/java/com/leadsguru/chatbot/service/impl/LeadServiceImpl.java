package com.leadsguru.chatbot.service.impl;

import com.leadsguru.chatbot.dto.LeadCaptureDto;
import com.leadsguru.chatbot.entity.Lead;
import com.leadsguru.chatbot.repository.LeadRepository;
import com.leadsguru.chatbot.service.LeadService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LeadServiceImpl implements LeadService {

    private final LeadRepository leadRepository;

    @Override
    @Transactional
    public Lead captureLead(LeadCaptureDto dto) {
        Lead lead = Lead.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .company(dto.getCompany())
                .message(dto.getMessage())
                .source(dto.getSource())
                .status(Lead.LeadStatus.NEW)
                .build();
        return leadRepository.save(lead);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Lead> getAllLeads() {
        return leadRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Lead> getLeadsByStatus(Lead.LeadStatus status) {
        return leadRepository.findByStatusOrderByCreatedAtDesc(status);
    }

    @Override
    @Transactional
    public Lead updateLeadStatus(Long id, Lead.LeadStatus status) {
        Lead lead = leadRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lead not found"));
        lead.setStatus(status);
        return leadRepository.save(lead);
    }
}
