package com.Medi_Connect.dto;

import lombok.Data;

@Data
public class SignupRequest {
    private String name;
    private String email;
    private String password;
    private String contact;
    private String dob;
    private Integer gender;
    private String address;
    private Integer userTypeId;
}

