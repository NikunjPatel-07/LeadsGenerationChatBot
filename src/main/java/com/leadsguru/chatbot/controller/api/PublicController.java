package com.leadsguru.chatbot.controller.api;

import com.leadsguru.chatbot.dto.ApiResponse;
import com.leadsguru.chatbot.dto.ContactMessageDto;
import com.leadsguru.chatbot.entity.*;
import com.leadsguru.chatbot.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/public")
@RequiredArgsConstructor
@CrossOrigin
public class PublicController {

    private final ServicePackageRepository servicePackageRepository;
    private final TestimonialRepository testimonialRepository;
    private final FaqRepository faqRepository;
    private final ContactMessageRepository contactMessageRepository;

    @GetMapping("/services")
    public ResponseEntity<ApiResponse<List<ServicePackage>>> getActiveServices() {
        return ResponseEntity.ok(ApiResponse.success(
                servicePackageRepository.findByActiveTrueOrderByDisplayOrderAsc()));
    }

    @GetMapping("/testimonials")
    public ResponseEntity<ApiResponse<List<Testimonial>>> getActiveTestimonials() {
        return ResponseEntity.ok(ApiResponse.success(
                testimonialRepository.findByActiveTrueOrderByDisplayOrderAsc()));
    }

    @GetMapping("/faqs")
    public ResponseEntity<ApiResponse<List<Faq>>> getActiveFaqs() {
        return ResponseEntity.ok(ApiResponse.success(
                faqRepository.findByActiveTrueOrderByDisplayOrderAsc()));
    }

    @PostMapping("/contact")
    public ResponseEntity<ApiResponse<ContactMessage>> submitContact(
            @RequestBody ContactMessage message) {
        message.setStatus(ContactMessage.MessageStatus.NEW);
        ContactMessage saved = contactMessageRepository.save(message);
        return ResponseEntity.ok(ApiResponse.success("Message sent successfully", saved));
    }
}
