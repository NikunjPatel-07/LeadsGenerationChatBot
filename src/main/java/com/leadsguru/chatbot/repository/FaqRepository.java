package com.leadsguru.chatbot.repository;

import com.leadsguru.chatbot.entity.Faq;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FaqRepository extends JpaRepository<Faq, Long> {

    List<Faq> findByActiveTrueOrderByDisplayOrderAsc();

    List<Faq> findByCategoryAndActiveTrueOrderByDisplayOrderAsc(String category);

    @Query("SELECT DISTINCT f.category FROM Faq f WHERE f.active = true ORDER BY f.category")
    List<String> findAllActiveCategories();

    List<Faq> findByQuestionContainingIgnoreCaseOrTagsContainingIgnoreCaseAndActiveTrue(
            String question, String tags);
}
