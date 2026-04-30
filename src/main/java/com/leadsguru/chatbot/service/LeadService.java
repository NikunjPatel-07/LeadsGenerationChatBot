package com.leadsguru.chatbot.service;

import com.leadsguru.chatbot.dto.LeadCaptureDto;
import com.leadsguru.chatbot.entity.Lead;

import java.util.List;

public interface LeadService {
    Lead captureLead(LeadCaptureDto dto);
    List<Lead> getAllLeads();
    List<Lead> getLeadsByStatus(Lead.LeadStatus status);
    Lead updateLeadStatus(Long id, Lead.LeadStatus status);
}
