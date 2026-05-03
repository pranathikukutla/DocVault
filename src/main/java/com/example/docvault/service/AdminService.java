package com.example.docvault.service;

import com.example.docvault.entity.UploadedDocument;
import com.example.docvault.entity.User;
import com.example.docvault.repository.DocumentRepository;
import com.example.docvault.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final UserRepository userRepository;
    private final DocumentRepository documentRepository;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public List<UploadedDocument> getAllDocuments() {
        return documentRepository.findAll();
    }

    public void deleteUser(String userId) {
        userRepository.deleteById(userId);
    }

    public void deleteDocument(String documentId) {
        documentRepository.deleteById(documentId);
    }
}