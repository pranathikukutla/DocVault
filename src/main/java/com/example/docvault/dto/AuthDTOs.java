package com.example.docvault.dto;

import lombok.*;

public class AuthDTOs {

    @Data
    public static class SignupRequest {
        private String name;
        private String email;
        private String password;
    }

    @Data
    public static class LoginRequest {
        private String email;
        private String password;
    }

    @AllArgsConstructor
    @Getter
    public static class AuthResponse {
        private String token;
        private String role;
        private String email;
    }
}