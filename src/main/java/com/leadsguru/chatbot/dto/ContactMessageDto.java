package com.leadsguru.chatbot.dto;

import com.leadsguru.chatbot.entity.ContactMessage;
import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContactMessageDto {

    private Long id;
    private String name;
    private String email;
    private String phone;
    private String subject;
    private String message;
    private ContactMessage.MessageStatus status;
    private LocalDateTime createdAt;

    public static ContactMessageDto fromEntity(ContactMessage msg) {
        return ContactMessageDto.builder()
                .id(msg.getId())
                .name(msg.getName())
                .email(msg.getEmail())
                .phone(msg.getPhone())
                .subject(msg.getSubject())
                .message(msg.getMessage())
                .status(msg.getStatus())
                .createdAt(msg.getCreatedAt())
                .build();
    }
}
