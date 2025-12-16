package com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.repository;

import com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.entity.AdvisorJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * JPA Repository for Advisor entities.
 */
@Repository
public interface AdvisorJpaRepository extends JpaRepository<AdvisorJpaEntity, Long> {
}
