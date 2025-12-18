package com.mangala.attendance_system.repository;

import com.mangala.attendance_system.entity.User;
import com.mangala.attendance_system.entity.enums.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    Boolean existsByEmail(String email);

    List<User> findBySchoolIdAndRole(Long schoolId, Role role);

    List<User> findBySchoolId(Long schoolId);

    List<User> findByTeacherInChargeId(Long ticId);

    List<User> findByIsApprovedFalse();

    List<User> findByRole(Role role);
}
