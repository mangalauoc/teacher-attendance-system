package com.mangala.attendance_system.repository;

import com.mangala.attendance_system.entity.UserRegistrationRequest;
import com.mangala.attendance_system.entity.enums.RegistrationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRegistrationRequestRepository extends JpaRepository<UserRegistrationRequest, Long> {

    List<UserRegistrationRequest> findByStatus(RegistrationStatus status);

    List<UserRegistrationRequest> findBySchoolIdAndStatus(Long schoolId, RegistrationStatus status);

    List<UserRegistrationRequest> findByEmail(String email);
}
