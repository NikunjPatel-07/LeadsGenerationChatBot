package com.leadsguru.chatbot.service;

import com.leadsguru.chatbot.dto.FaqDto;
import com.leadsguru.chatbot.entity.Faq;

import java.util.List;

public interface FaqService {
    List<FaqDto> getAllActiveFaqs();
    List<FaqDto> getFaqsByCategory(String category);
    List<String> getAllCategories();
    FaqDto getFaqById(Long id);
    FaqDto createFaq(FaqDto dto);
    FaqDto updateFaq(Long id, FaqDto dto);
    void deleteFaq(Long id);
    List<FaqDto> searchFaqs(String query);
}
