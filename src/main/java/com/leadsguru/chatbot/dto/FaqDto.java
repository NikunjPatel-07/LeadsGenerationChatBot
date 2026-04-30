package com.leadsguru.chatbot.dto;

import com.leadsguru.chatbot.entity.Faq;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FaqDto {

    private Long id;
    private String question;
    private String answer;
    private String category;
    private String tags;
    private int displayOrder;
    private boolean active;
    private int viewCount;

    public static FaqDto fromEntity(Faq faq) {
        return FaqDto.builder()
                .id(faq.getId())
                .question(faq.getQuestion())
                .answer(faq.getAnswer())
                .category(faq.getCategory())
                .tags(faq.getTags())
                .displayOrder(faq.getDisplayOrder())
                .active(faq.isActive())
                .viewCount(faq.getViewCount())
                .build();
    }
}
