package com.mangala.attendance_system.controller;

import com.mangala.attendance_system.dto.response.ApiResponse;
import com.mangala.attendance_system.entity.UserRegistrationRequest;
import com.mangala.attendance_system.security.UserPrincipal;
import com.mangala.attendance_system.service.RegistrationService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('ADMIN', 'PRINCIPAL')")
public class AdminController {

    private final RegistrationService registrationService;

    @GetMapping("/registrations/pending")
    public ResponseEntity<List<UserRegistrationRequest>> getPendingRegistrations(
            @AuthenticationPrincipal UserPrincipal userPrincipal) {
        List<UserRegistrationRequest> requests = registrationService.getPendingRequests(userPrincipal.getId());
        return ResponseEntity.ok(requests);
    }

    @PostMapping("/registrations/{id}/approve")
    public ResponseEntity<ApiResponse> approveRegistration(
            @PathVariable Long id,
            @AuthenticationPrincipal UserPrincipal userPrincipal) {
        registrationService.approveRequest(id, userPrincipal.getId());
        return ResponseEntity.ok(ApiResponse.success("Registration approved successfully"));
    }

    @PostMapping("/registrations/{id}/reject")
    public ResponseEntity<ApiResponse> rejectRegistration(
            @PathVariable Long id,
            @RequestBody RejectionRequest request,
            @AuthenticationPrincipal UserPrincipal userPrincipal) {
        registrationService.rejectRequest(id, userPrincipal.getId(), request.getReason());
        return ResponseEntity.ok(ApiResponse.success("Registration rejected"));
    }

    @Data
    static class RejectionRequest {
        private String reason;
    }
}
