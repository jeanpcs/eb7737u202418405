package com.electromove.charging.platform.u202418405.shared.infrastructure.persistence.jpa.entities;
 
 
import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
 
 
import java.time.LocalDateTime;
 
 
/**
 * Base persistence entity with automatic createdAt and updatedAt (internal use only).
 *
 * @author Jean Pierre Condor Sandoval
 */
@Getter
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class AuditableEntity {
 
 
    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;
 
 
    @LastModifiedDate
    @Column(nullable = false)
    private LocalDateTime updatedAt;
}
