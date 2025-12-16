package com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.repository;

import com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.entity.ClientJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * JPA Repository for Client entities.
 */
@Repository
public interface ClientJpaRepository extends JpaRepository<ClientJpaEntity, Long> {
}
