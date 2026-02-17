package com.example.app.repository;

import com.example.app.model.AuditLog;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

public interface AuditLogRepository extends JpaRepository<AuditLog, UUID> {
    List<AuditLog> findByUserId(UUID userId);
    Page<AuditLog> findByUserId(UUID userId, Pageable pageable);
    
    @Query("SELECT al FROM AuditLog al WHERE al.createdAt BETWEEN :startDate AND :endDate ORDER BY al.createdAt DESC")
    List<AuditLog> findByDateRange(@Param("startDate") Instant startDate, @Param("endDate") Instant endDate);
    
    @Query("SELECT al FROM AuditLog al WHERE al.user.id = :userId AND al.createdAt BETWEEN :startDate AND :endDate")
    List<AuditLog> findByUserAndDateRange(@Param("userId") UUID userId, @Param("startDate") Instant startDate, @Param("endDate") Instant endDate);
}