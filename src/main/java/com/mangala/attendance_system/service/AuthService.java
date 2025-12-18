package com.mangala.attendance_system.service;

import com.mangala.attendance_system.dto.request.LoginRequest;
import com.mangala.attendance_system.dto.response.LoginResponse;
import com.mangala.attendance_system.entity.User;
import com.mangala.attendance_system.exception.BadRequestException;
import com.mangala.attendance_system.repository.UserRepository;
import com.mangala.attendance_system.security.JwtTokenProvider;
import com.mangala.attendance_system.security.UserPrincipal;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider tokenProvider;
    private final UserRepository userRepository;

    public LoginResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = tokenProvider.generateToken(authentication);

        UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();

        if (!userPrincipal.getIsApproved()) {
            throw new BadRequestException("Your account is pending approval. Please wait for administrator approval.");
        }

        if (!userPrincipal.getIsActive()) {
            throw new BadRequestException("Your account has been deactivated. Please contact the administrator.");
        }

        return LoginResponse.builder()
            .token(jwt)
            .tokenType("Bearer")
            .userId(userPrincipal.getId())
            .email(userPrincipal.getEmail())
            .fullName(userPrincipal.getFullName())
            .role(userPrincipal.getRole())
            .schoolId(userPrincipal.getSchoolId())
            .build();
    }

    public User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
        return userRepository.findById(userPrincipal.getId())
            .orElseThrow(() -> new BadRequestException("User not found"));
    }
}
