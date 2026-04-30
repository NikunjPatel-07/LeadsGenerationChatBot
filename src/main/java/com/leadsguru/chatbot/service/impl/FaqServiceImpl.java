package com.leadsguru.chatbot.service.impl;

import com.leadsguru.chatbot.dto.FaqDto;
import com.leadsguru.chatbot.entity.Faq;
import com.leadsguru.chatbot.repository.FaqRepository;
import com.leadsguru.chatbot.service.FaqService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FaqServiceImpl implements FaqService {

    private final FaqRepository faqRepository;

    @Override
    @Transactional(readOnly = true)
    public List<FaqDto> getAllActiveFaqs() {
        return faqRepository.findByActiveTrueOrderByDisplayOrderAsc()
                .stream()
                .map(FaqDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<FaqDto> getFaqsByCategory(String category) {
        return faqRepository.findByCategoryAndActiveTrueOrderByDisplayOrderAsc(category)
                .stream()
                .map(FaqDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<String> getAllCategories() {
        return faqRepository.findAllActiveCategories();
    }

    @Override
    @Transactional(readOnly = true)
    public FaqDto getFaqById(Long id) {
        Faq faq = faqRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("FAQ not found"));
        faq.setViewCount(faq.getViewCount() + 1);
        faqRepository.save(faq);
        return FaqDto.fromEntity(faq);
    }

    @Override
    @Transactional
    public FaqDto createFaq(FaqDto dto) {
        Faq faq = Faq.builder()
                .question(dto.getQuestion())
                .answer(dto.getAnswer())
                .category(dto.getCategory())
                .tags(dto.getTags())
                .displayOrder(dto.getDisplayOrder())
                .active(dto.isActive())
                .build();
        return FaqDto.fromEntity(faqRepository.save(faq));
    }

    @Override
    @Transactional
    public FaqDto updateFaq(Long id, FaqDto dto) {
        Faq faq = faqRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("FAQ not found"));
        faq.setQuestion(dto.getQuestion());
        faq.setAnswer(dto.getAnswer());
        faq.setCategory(dto.getCategory());
        faq.setTags(dto.getTags());
        faq.setDisplayOrder(dto.getDisplayOrder());
        faq.setActive(dto.isActive());
        return FaqDto.fromEntity(faqRepository.save(faq));
    }

    @Override
    @Transactional
    public void deleteFaq(Long id) {
        faqRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<FaqDto> searchFaqs(String query) {
        return faqRepository.findByQuestionContainingIgnoreCaseOrTagsContainingIgnoreCaseAndActiveTrue(query, query)
                .stream()
                .map(FaqDto::fromEntity)
                .collect(Collectors.toList());
    }
}
