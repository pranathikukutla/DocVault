package com.example.docvault.service;

import org.apache.tika.Tika;
import org.springframework.stereotype.Service;

import java.io.File;

@Service
public class TextExtractionService {

    private final Tika tika = new Tika();

    public String extractText(String filePath) {

        try {
            return tika.parseToString(new File(filePath));
        } catch (Exception e) {
            throw new RuntimeException("Failed to extract text", e);
        }
    }
}