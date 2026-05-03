package com.example.docvault.controller;

import com.example.docvault.entity.UploadedDocument;
import com.example.docvault.entity.User;
import com.example.docvault.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @GetMapping("/users")
    public ResponseEntity<List<User>> getUsers() {
        return ResponseEntity.ok(adminService.getAllUsers());
    }

    @GetMapping("/documents")
    public ResponseEntity<List<UploadedDocument>> getDocuments() {
        return ResponseEntity.ok(adminService.getAllDocuments());
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable String id) {
        adminService.deleteUser(id);
        return ResponseEntity.ok("User deleted");
    }

    @DeleteMapping("/documents/{id}")
    public ResponseEntity<?> deleteDocument(@PathVariable String id) {
        adminService.deleteDocument(id);
        return ResponseEntity.ok("Document deleted");
    }
}