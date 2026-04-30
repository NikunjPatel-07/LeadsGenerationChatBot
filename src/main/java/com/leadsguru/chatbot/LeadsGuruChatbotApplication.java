package com.leadsguru.chatbot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableCaching
@EnableAsync
public class LeadsGuruChatbotApplication {

    public static void main(String[] args) {
        SpringApplication.run(LeadsGuruChatbotApplication.class, args);
    }
}
