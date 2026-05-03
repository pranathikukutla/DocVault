package com.example.docvault.controller;

import com.example.docvault.entity.UploadedDocument;
import com.example.docvault.entity.User;
import com.example.docvault.repository.UserRepository;
import com.example.docvault.service.DocumentService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final DocumentService documentService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // ✅ REGISTER API
    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody User user) {

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return ResponseEntity.ok(userRepository.save(user));
    }

    // Upload Document
    @PostMapping("/upload")
    public ResponseEntity<UploadedDocument> upload(
            @RequestParam("file") MultipartFile file,
            Authentication authentication) throws Exception {

        String email = authentication.getName();
        return ResponseEntity.ok(
                documentService.uploadDocument(file, email));
    }

    // Get User Documents
    @GetMapping("/documents")
    public ResponseEntity<List<UploadedDocument>> getDocs(
            Authentication authentication) {

        String email = authentication.getName();
        return ResponseEntity.ok(
                documentService.getUserDocuments(email));
    }
}