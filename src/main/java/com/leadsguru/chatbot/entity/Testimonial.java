package com.leadsguru.chatbot.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "testimonials")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Testimonial {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column
    private String title;

    @Column
    private String company;

    @Column(nullable = false, length = 2000)
    private String content;

    @Column
    private Integer rating = 5;

    @Column
    private String avatarUrl;

    @Column(nullable = false)
    private boolean active = true;

    @Column
    private int displayOrder = 0;

    @CreationTimestamp
    private LocalDateTime createdAt;
}
