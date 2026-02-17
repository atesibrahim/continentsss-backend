package com.example.app.service;

import com.example.app.model.AuditLog;
import com.example.app.repository.AuditLogRepository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

public class AuditLogService {
    
    @Autowired
    private AuditLogRepository auditLogRepository;
    
    @Transactional(readOnly = true)
    public Optional<AuditLog> findById(UUID id) {
        return auditLogRepository.findById(id);
    }
    
    @Transactional(readOnly = true)
    public List<AuditLog> findByUserId(UUID userId) {
        return auditLogRepository.findByUserId(userId);
    }
    
    @Transactional(readOnly = true)
    public List<AuditLog> findByEntityType(String entityType) {
        return auditLogRepository.findByEntityType(entityType);
    }
    
    @Transactional(readOnly = true)
    public List<AuditLog> findByAction(String action) {
        return auditLogRepository.findByAction(action);
    }
    
    @Transactional(readOnly = true)
    public Page<AuditLog> findAll(Pageable pageable) {
        return auditLogRepository.findAll(pageable);
    }
    
    @Transactional(readOnly = true)
    public List<AuditLog> findByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return auditLogRepository.findByCreatedAtBetween(startDate, endDate);
    }
    
    @Transactional(readOnly = true)
    public List<AuditLog> findByUserAndDateRange(UUID userId, LocalDateTime startDate, LocalDateTime endDate) {
        return auditLogRepository.findByUserIdAndCreatedAtBetween(userId, startDate, endDate);
    }
    
    @Transactional
    public AuditLog createLog(UUID userId, String action, String entityType, UUID entityId, String details) {
        AuditLog auditLog = new AuditLog();
        auditLog.setId(UUID.randomUUID());
        auditLog.setUserId(userId);
        auditLog.setAction(action);
        auditLog.setEntityType(entityType);
        auditLog.setEntityId(entityId);
        auditLog.setDetails(details);
        auditLog.setCreatedAt(LocalDateTime.now());
        return auditLogRepository.save(auditLog);
    }
    
    @Transactional
    public AuditLog save(AuditLog auditLog) {
        if (auditLog.getId() == null) {
            auditLog.setId(UUID.randomUUID());
        }
        if (auditLog.getCreatedAt() == null) {
            auditLog.setCreatedAt(LocalDateTime.now());
        }
        return auditLogRepository.save(auditLog);
    }
    
    @Transactional
    public void delete(UUID id) {
        auditLogRepository.deleteById(id);
    }
    
    @Transactional(readOnly = true)
    public long countAll() {
        return auditLogRepository.count();
    }
}