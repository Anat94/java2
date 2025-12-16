package com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.repository;

import com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.entity.AccountJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * JPA Repository for Account entities.
 */
@Repository
public interface AccountJpaRepository extends JpaRepository<AccountJpaEntity, Long> {
    
    List<AccountJpaEntity> findByClientId(Long clientId);
}
