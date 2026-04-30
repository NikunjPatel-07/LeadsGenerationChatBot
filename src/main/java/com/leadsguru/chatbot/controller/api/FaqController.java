package com.leadsguru.chatbot.controller.api;

import com.leadsguru.chatbot.dto.ApiResponse;
import com.leadsguru.chatbot.dto.FaqDto;
import com.leadsguru.chatbot.service.FaqService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/faqs")
@RequiredArgsConstructor
@CrossOrigin
public class FaqController {

    private final FaqService faqService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<FaqDto>>> getAllFaqs() {
        return ResponseEntity.ok(ApiResponse.success(faqService.getAllActiveFaqs()));
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<ApiResponse<List<FaqDto>>> getFaqsByCategory(@PathVariable String category) {
        return ResponseEntity.ok(ApiResponse.success(faqService.getFaqsByCategory(category)));
    }

    @GetMapping("/categories")
    public ResponseEntity<ApiResponse<List<String>>> getAllCategories() {
        return ResponseEntity.ok(ApiResponse.success(faqService.getAllCategories()));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<FaqDto>>> searchFaqs(@RequestParam String query) {
        return ResponseEntity.ok(ApiResponse.success(faqService.searchFaqs(query)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<FaqDto>> getFaqById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(faqService.getFaqById(id)));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<FaqDto>> createFaq(@RequestBody FaqDto dto) {
        return ResponseEntity.ok(ApiResponse.success("FAQ created", faqService.createFaq(dto)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<FaqDto>> updateFaq(@PathVariable Long id, @RequestBody FaqDto dto) {
        return ResponseEntity.ok(ApiResponse.success("FAQ updated", faqService.updateFaq(id, dto)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteFaq(@PathVariable Long id) {
        faqService.deleteFaq(id);
        return ResponseEntity.ok(ApiResponse.success("FAQ deleted", null));
    }
}
