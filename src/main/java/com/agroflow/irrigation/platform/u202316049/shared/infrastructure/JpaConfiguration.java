package com.agroflow.irrigation.platform.u202316049.shared.infrastructure;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Enables automatic JPA auditing timestamps.
 *
 * @author Jefferson Morales
 */
@Configuration
@EnableJpaAuditing
public class JpaConfiguration {
}
