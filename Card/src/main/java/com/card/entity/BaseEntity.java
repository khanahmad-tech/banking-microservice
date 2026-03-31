package com.card.entity;

import java.time.LocalDateTime;

import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@MappedSuperclass
@EntityListeners(AuditListener.class)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BaseEntity {

	private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
