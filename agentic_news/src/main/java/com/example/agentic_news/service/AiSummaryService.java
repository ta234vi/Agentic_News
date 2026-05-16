package com.example.agentic_news.service;

import org.springframework.stereotype.Service;

@Service
public class AiSummaryService {

    public String generateSummary(String text) {

        if(text == null || text.isEmpty()) {
            return "No content available";
        }

        // Temporary summary logic
        return text.substring(0, Math.min(text.length(), 100)) + "...";
    }
}