package com.Medi_Connect.controller;

import com.Medi_Connect.dto.ApiResponse;
import com.Medi_Connect.dto.DoctorDTO;
import com.Medi_Connect.dto.DoctorProfileRequest;
import com.Medi_Connect.security.JwtUtil;
import com.Medi_Connect.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/doctor")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    @Autowired
    private JwtUtil jwtUtil;

    @GetMapping("/profile")
    public ResponseEntity<ApiResponse> getDoctorProfile(@RequestHeader("Authorization") String authHeader) {

        Integer userId = getUserIdFromToken(authHeader);
        if (userId == null) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, "Invalid token"));
        }

        DoctorDTO doctor = doctorService.getDoctorByUserId(userId);

        if (doctor == null) {
            return ResponseEntity.ok(new ApiResponse(false, "Profile not configured yet"));
        }

        return ResponseEntity.ok(new ApiResponse(true, "Profile fetched", doctor));
    }

    @PostMapping("/profile/configure")
    public ResponseEntity<ApiResponse> configureDoctorProfile(
            @RequestHeader("Authorization") String authHeader,
            @RequestBody DoctorProfileRequest request) {

        Integer userId = getUserIdFromToken(authHeader);
        if (userId == null) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, "Invalid token"));
        }

        DoctorDTO doctor = doctorService.configureDoctorProfile(userId, request);

        if (doctor == null) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, "Failed to configure profile"));
        }

        return ResponseEntity.ok(new ApiResponse(true, "Profile updated successfully", doctor));
    }

    private Integer getUserIdFromToken(String authHeader) {
        try {
            String token = authHeader.substring(7);
            return jwtUtil.getUserIdFromToken(token);
        } catch (Exception e) {
            return null;
        }
    }
}
