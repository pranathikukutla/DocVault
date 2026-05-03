package com.example.docvault.repository;

import com.example.docvault.entity.UploadedDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface DocumentRepository
        extends MongoRepository<UploadedDocument, String> {

    List<UploadedDocument> findByUploadedBy(String email);
}