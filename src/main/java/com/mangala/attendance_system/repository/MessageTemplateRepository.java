package com.mangala.attendance_system.repository;

import com.mangala.attendance_system.entity.MessageTemplate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MessageTemplateRepository extends JpaRepository<MessageTemplate, Long> {

    // Find school-specific template first, fallback to system-wide
    @Query("SELECT m FROM MessageTemplate m WHERE m.templateKey = :key " +
           "AND (m.school.id = :schoolId OR m.school IS NULL) " +
           "AND m.isActive = true " +
           "ORDER BY m.school.id DESC NULLS LAST")
    Optional<MessageTemplate> findTemplateByKeyAndSchool(
        @Param("key") String templateKey,
        @Param("schoolId") Long schoolId);

    // Find all templates for a school (includes system-wide)
    @Query("SELECT m FROM MessageTemplate m WHERE " +
           "(m.school.id = :schoolId OR m.school IS NULL) " +
           "AND m.isActive = true")
    List<MessageTemplate> findBySchoolOrSystemWide(@Param("schoolId") Long schoolId);

    // Find only system-wide templates
    List<MessageTemplate> findBySchoolIsNullAndIsActive(Boolean isActive);

    // Find only school-specific templates
    List<MessageTemplate> findBySchoolIdAndIsActive(Long schoolId, Boolean isActive);
}
