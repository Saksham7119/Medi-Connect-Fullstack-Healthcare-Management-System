package com.Medi_Connect.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuthResponse {
    private String token;
    private Integer userType;
    private Integer userId;
    private String name;
    private String email;
    private boolean success;
    private String message;
}

