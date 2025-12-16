package com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.repository;

import com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.entity.AgencyJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * JPA Repository for Agency entities.
 */
@Repository
public interface AgencyJpaRepository extends JpaRepository<AgencyJpaEntity, String> {
}
