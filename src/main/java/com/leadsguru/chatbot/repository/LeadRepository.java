package com.leadsguru.chatbot.repository;

import com.leadsguru.chatbot.entity.Lead;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface LeadRepository extends JpaRepository<Lead, Long> {

    List<Lead> findByStatusOrderByCreatedAtDesc(Lead.LeadStatus status);

    long countByCreatedAtAfter(LocalDateTime date);

    @Query("SELECT COUNT(l) FROM Lead l WHERE l.createdAt >= :startOfDay")
    long countTodayLeads(LocalDateTime startOfDay);

    @Query("SELECT l.status, COUNT(l) FROM Lead l GROUP BY l.status")
    List<Object[]> countByStatus();
}
