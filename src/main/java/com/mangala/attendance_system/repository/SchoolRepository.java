package com.mangala.attendance_system.repository;

import com.mangala.attendance_system.entity.School;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SchoolRepository extends JpaRepository<School, Long> {

    List<School> findByIsActive(Boolean isActive);
}
