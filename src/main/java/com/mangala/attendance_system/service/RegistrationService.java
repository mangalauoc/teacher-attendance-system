package com.mangala.attendance_system.service;

import com.mangala.attendance_system.dto.request.RegistrationRequest;
import com.mangala.attendance_system.entity.School;
import com.mangala.attendance_system.entity.User;
import com.mangala.attendance_system.entity.UserRegistrationRequest;
import com.mangala.attendance_system.entity.enums.RegistrationStatus;
import com.mangala.attendance_system.entity.enums.Role;
import com.mangala.attendance_system.exception.BadRequestException;
import com.mangala.attendance_system.exception.ResourceNotFoundException;
import com.mangala.attendance_system.exception.UnauthorizedException;
import com.mangala.attendance_system.repository.SchoolRepository;
import com.mangala.attendance_system.repository.UserRegistrationRequestRepository;
import com.mangala.attendance_system.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RegistrationService {

    private final UserRegistrationRequestRepository registrationRequestRepository;
    private final UserRepository userRepository;
    private final SchoolRepository schoolRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public void submitRegistrationRequest(RegistrationRequest request) {
        // Validate school exists
        School school = schoolRepository.findById(request.getSchoolId())
            .orElseThrow(() -> new ResourceNotFoundException("School", "id", request.getSchoolId()));

        // Check if email already exists
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email already registered");
        }

        // Check if there's already a pending request
        List<UserRegistrationRequest> existingRequests = registrationRequestRepository.findByEmail(request.getEmail());
        boolean hasPending = existingRequests.stream()
            .anyMatch(r -> r.getStatus() == RegistrationStatus.PENDING);

        if (hasPending) {
            throw new BadRequestException("You already have a pending registration request");
        }

        // Validate role (Admin cannot self-register)
        if (request.getRequestedRole() == Role.ADMIN) {
            throw new BadRequestException("Cannot request Admin role through self-registration");
        }

        UserRegistrationRequest regRequest = UserRegistrationRequest.builder()
            .email(request.getEmail())
            .fullName(request.getFullName())
            .phone(request.getPhone())
            .requestedRole(request.getRequestedRole())
            .school(school)
            .status(RegistrationStatus.PENDING)
            .notes(request.getNotes())
            .build();

        registrationRequestRepository.save(regRequest);
    }

    public List<UserRegistrationRequest> getPendingRequests(Long approverId) {
        User approver = userRepository.findById(approverId)
            .orElseThrow(() -> new ResourceNotFoundException("User", "id", approverId));

        if (approver.getRole() == Role.ADMIN) {
            // Admin can see all pending requests
            return registrationRequestRepository.findByStatus(RegistrationStatus.PENDING);
        } else if (approver.getRole() == Role.PRINCIPAL) {
            // Principal can see pending requests for their school
            return registrationRequestRepository.findBySchoolIdAndStatus(
                approver.getSchool().getId(), RegistrationStatus.PENDING);
        } else {
            throw new UnauthorizedException("Only Admin and Principal can view registration requests");
        }
    }

    @Transactional
    public void approveRequest(Long requestId, Long approverId) {
        UserRegistrationRequest request = registrationRequestRepository.findById(requestId)
            .orElseThrow(() -> new ResourceNotFoundException("Registration request", "id", requestId));

        User approver = userRepository.findById(approverId)
            .orElseThrow(() -> new ResourceNotFoundException("User", "id", approverId));

        // Validate approver has permission
        if (!canApprove(approver, request)) {
            throw new UnauthorizedException("You cannot approve this request");
        }

        if (request.getStatus() != RegistrationStatus.PENDING) {
            throw new BadRequestException("This request has already been processed");
        }

        // Generate temporary password
        String tempPassword = generateTemporaryPassword();

        // Create user account
        User newUser = User.builder()
            .email(request.getEmail())
            .fullName(request.getFullName())
            .phone(request.getPhone())
            .role(request.getRequestedRole())
            .school(request.getSchool())
            .password(passwordEncoder.encode(tempPassword))
            .isApproved(true)
            .isActive(true)
            .build();

        userRepository.save(newUser);

        // Update request status
        request.setStatus(RegistrationStatus.APPROVED);
        request.setReviewedBy(approver);
        request.setReviewedAt(LocalDateTime.now());
        registrationRequestRepository.save(request);

        // TODO: Send notification to user with temporary password
        // In a real application, you would send this via email
        // For now, we'll log it (in production, use proper email service)
        System.out.println("Temporary password for " + newUser.getEmail() + ": " + tempPassword);
    }

    @Transactional
    public void rejectRequest(Long requestId, Long approverId, String reason) {
        UserRegistrationRequest request = registrationRequestRepository.findById(requestId)
            .orElseThrow(() -> new ResourceNotFoundException("Registration request", "id", requestId));

        User approver = userRepository.findById(approverId)
            .orElseThrow(() -> new ResourceNotFoundException("User", "id", approverId));

        // Validate approver has permission
        if (!canApprove(approver, request)) {
            throw new UnauthorizedException("You cannot reject this request");
        }

        if (request.getStatus() != RegistrationStatus.PENDING) {
            throw new BadRequestException("This request has already been processed");
        }

        // Update request status
        request.setStatus(RegistrationStatus.REJECTED);
        request.setReviewedBy(approver);
        request.setReviewedAt(LocalDateTime.now());
        request.setRejectionReason(reason);
        registrationRequestRepository.save(request);
    }

    private boolean canApprove(User approver, UserRegistrationRequest request) {
        if (approver.getRole() == Role.ADMIN) {
            return true;
        }

        if (approver.getRole() == Role.PRINCIPAL &&
            approver.getSchool().getId().equals(request.getSchool().getId())) {
            return true;
        }

        return false;
    }

    private String generateTemporaryPassword() {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        SecureRandom random = new SecureRandom();
        StringBuilder password = new StringBuilder(12);

        for (int i = 0; i < 12; i++) {
            password.append(chars.charAt(random.nextInt(chars.length())));
        }

        return password.toString();
    }
}
