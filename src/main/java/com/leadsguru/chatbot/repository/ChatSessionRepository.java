package com.leadsguru.chatbot.repository;

import com.leadsguru.chatbot.entity.ChatSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface ChatSessionRepository extends JpaRepository<ChatSession, Long> {

    Optional<ChatSession> findBySessionId(String sessionId);

    long countByCreatedAtAfter(LocalDateTime date);

    @Query("SELECT COUNT(cs) FROM ChatSession cs WHERE cs.createdAt >= :startOfDay")
    long countTodaySessions(LocalDateTime startOfDay);
}
