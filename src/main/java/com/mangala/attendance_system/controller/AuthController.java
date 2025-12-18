package com.mangala.attendance_system.controller;

import com.mangala.attendance_system.dto.request.LoginRequest;
import com.mangala.attendance_system.dto.request.RegistrationRequest;
import com.mangala.attendance_system.dto.response.ApiResponse;
import com.mangala.attendance_system.dto.response.LoginResponse;
import com.mangala.attendance_system.entity.User;
import com.mangala.attendance_system.security.UserPrincipal;
import com.mangala.attendance_system.service.AuthService;
import com.mangala.attendance_system.service.RegistrationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final RegistrationService registrationService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        LoginResponse response = authService.login(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse> register(@Valid @RequestBody RegistrationRequest request) {
        registrationService.submitRegistrationRequest(request);
        return ResponseEntity.ok(ApiResponse.success(
            "Registration request submitted successfully. Please wait for administrator approval."
        ));
    }

    @GetMapping("/me")
    public ResponseEntity<User> getCurrentUser(@AuthenticationPrincipal UserPrincipal userPrincipal) {
        User user = authService.getCurrentUser();
        return ResponseEntity.ok(user);
    }
}
