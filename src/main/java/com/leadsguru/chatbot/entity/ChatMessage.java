package com.leadsguru.chatbot.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "chat_messages")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChatMessage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "session_id", nullable = false)
    private ChatSession chatSession;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MessageType type;

    @Column(nullable = false, length = 4000)
    private String content;

    @Column
    private String intent;

    @Column
    private Double confidence;

    @Column
    private boolean containsCta = false;

    @Column
    private String ctaAction;

    @CreationTimestamp
    private LocalDateTime createdAt;

    public enum MessageType {
        USER, BOT, SYSTEM
    }
}
