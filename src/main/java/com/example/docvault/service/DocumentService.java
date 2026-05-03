package com.example.docvault.service;

import com.example.docvault.entity.UploadedDocument;
import com.example.docvault.repository.DocumentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DocumentService {

    private final FileStorageService fileStorageService;
    private final TextExtractionService textExtractionService;
    private final AiSummaryService aiSummaryService;
    private final DocumentRepository documentRepository;

    public UploadedDocument uploadDocument(
            MultipartFile file,
            String userEmail) throws Exception {

        String filePath =
                fileStorageService.saveFile(file);

        String extractedText =
                textExtractionService.extractText(filePath);

        String summary =
                aiSummaryService.generateSummary(extractedText);

        UploadedDocument document =
                UploadedDocument.builder()
                        .fileName(file.getOriginalFilename())
                        .filePath(filePath)
                        .extractedText(extractedText)
                        .summary(summary)
                        .uploadedBy(userEmail)
                        .uploadedAt(LocalDateTime.now())
                        .build();

        return documentRepository.save(document);
    }

    public List<UploadedDocument> getUserDocuments(
            String email) {

        return documentRepository.findByUploadedBy(email);
    }
}