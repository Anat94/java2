package com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.repository;

import com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.entity.BankCardJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * JPA Repository for BankCard entities.
 */
@Repository
public interface BankCardJpaRepository extends JpaRepository<BankCardJpaEntity, Long> {
    
    List<BankCardJpaEntity> findByClientId(Long clientId);
}
