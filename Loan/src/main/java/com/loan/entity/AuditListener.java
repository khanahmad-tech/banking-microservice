package com.loan.entity;

import java.time.LocalDateTime;
import jakarta.persistence.*;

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
