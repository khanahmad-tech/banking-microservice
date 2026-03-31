package com.card.entity;

import java.time.LocalDateTime;

import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

public class AuditListener {

	@PrePersist
    public void beforeSave(BaseEntity e) {
        e.setCreatedAt(LocalDateTime.now());
        e.setUpdatedAt(LocalDateTime.now());
    }

    @PreUpdate
    public void beforeUpdate(BaseEntity e) {
        e.setUpdatedAt(LocalDateTime.now());
    }
}
