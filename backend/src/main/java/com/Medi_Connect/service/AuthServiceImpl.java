package com.Medi_Connect.service;

import com.Medi_Connect.dto.AuthResponse;
import com.Medi_Connect.dto.LoginRequest;
import com.Medi_Connect.dto.SignupRequest;
import com.Medi_Connect.entity.User;
import com.Medi_Connect.repository.UserRepository;
import com.Medi_Connect.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Date;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public AuthResponse login(LoginRequest request) {
        AuthResponse response = new AuthResponse();

        if (request.getEmail() == null || request.getEmail().isEmpty()) {
            response.setSuccess(false);
            response.setMessage("Email is required");
            return response;
        }
        if (request.getPassword() == null || request.getPassword().isEmpty()) {
            response.setSuccess(false);
            response.setMessage("Password is required");
            return response;
        }

        User user = userRepository.findByEmailAndPassword(
                request.getEmail().trim(), request.getPassword());

        if (user == null) {
            response.setSuccess(false);
            response.setMessage("Invalid email or password");
            return response;
        }

        String token = jwtUtil.generateToken(user.getUserId(), user.getEmail(), user.getUserTypeId());
        response.setSuccess(true);
        response.setMessage("Login successful");
        response.setToken(token);
        response.setUserId(user.getUserId());
        response.setUserType(user.getUserTypeId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        return response;
    }

    @Override
    public AuthResponse signup(SignupRequest request) {
        AuthResponse response = new AuthResponse();

        if (request.getName() == null || request.getName().isEmpty()) {
            response.setSuccess(false);
            response.setMessage("Name is required");
            return response;
        }
        if (request.getEmail() == null || request.getEmail().isEmpty()) {
            response.setSuccess(false);
            response.setMessage("Email is required");
            return response;
        }
        if (request.getPassword() == null || request.getPassword().isEmpty()) {
            response.setSuccess(false);
            response.setMessage("Password is required");
            return response;
        }
        if (userRepository.existsByEmail(request.getEmail().trim())) {
            response.setSuccess(false);
            response.setMessage("Email already registered");
            return response;
        }

        User newUser = new User();
        newUser.setName(request.getName().trim());
        newUser.setEmail(request.getEmail().trim().toLowerCase());
        newUser.setPassword(request.getPassword());
        newUser.setContact(request.getContact());
        newUser.setAddress(request.getAddress() != null ? request.getAddress() : "");

        newUser.setGender(request.getGender() != null ? request.getGender() : 1);

        newUser.setUserTypeId(request.getUserTypeId());
        newUser.setStatusId(1);

        if (request.getDob() != null && !request.getDob().isEmpty()) {
            try {
                Date dob = new SimpleDateFormat("yyyy-MM-dd").parse(request.getDob());
                newUser.setDob(dob);
            } catch (Exception e) {
                System.out.println("Could not parse dob: " + request.getDob());
            }
        }

        User saved = userRepository.save(newUser);
        String token = jwtUtil.generateToken(saved.getUserId(), saved.getEmail(), saved.getUserTypeId());

        response.setSuccess(true);
        response.setMessage("Account created successfully!");
        response.setToken(token);
        response.setUserId(saved.getUserId());
        response.setUserType(saved.getUserTypeId());
        response.setName(saved.getName());
        response.setEmail(saved.getEmail());
        return response;
    }
}
