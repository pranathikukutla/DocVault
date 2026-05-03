package com.example.docvault.service;

import org.springframework.stereotype.Service;

@Service
public class AiSummaryService {

    public String generateSummary(String text) {

        if (text == null || text.length() < 200) {
            return text;
        }

        return text.substring(0, 200) + "... (summary)";
    }
}