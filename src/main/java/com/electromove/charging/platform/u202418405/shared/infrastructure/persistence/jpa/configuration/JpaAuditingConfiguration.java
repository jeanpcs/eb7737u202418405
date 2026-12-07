package com.electromove.charging.platform.u202418405.shared.infrastructure.persistence.jpa.configuration;
 
 
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
 
 
/**
 * Enables Spring Data JPA auditing.
 *
 * @author Jean Pierre Condor Sandoval
 */
@Configuration
@EnableJpaAuditing
public class JpaAuditingConfiguration {
}
