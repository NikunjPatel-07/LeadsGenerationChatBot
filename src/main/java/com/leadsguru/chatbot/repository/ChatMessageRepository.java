package com.leadsguru.chatbot.repository;

import com.leadsguru.chatbot.entity.ChatMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {

    List<ChatMessage> findByChatSession_SessionIdOrderByCreatedAtAsc(String sessionId);

    @Query("SELECT COUNT(cm) FROM ChatMessage cm")
    long countAllMessages();
}
