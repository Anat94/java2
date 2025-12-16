package com.example.projet_babin_anatole.infrastructure.adapter.out.persistence;

import com.example.projet_babin_anatole.domain.model.Advisor;
import com.example.projet_babin_anatole.domain.port.out.AdvisorRepositoryPort;
import com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.entity.AdvisorJpaEntity;
import com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.mapper.AdvisorMapper;
import com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.repository.AdvisorJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Persistence adapter implementing AdvisorRepositoryPort.
 */
@Component
public class AdvisorPersistenceAdapter implements AdvisorRepositoryPort {

    private final AdvisorJpaRepository advisorJpaRepository;
    private final AdvisorMapper advisorMapper;

    public AdvisorPersistenceAdapter(AdvisorJpaRepository advisorJpaRepository, 
                                    AdvisorMapper advisorMapper) {
        this.advisorJpaRepository = advisorJpaRepository;
        this.advisorMapper = advisorMapper;
    }

    @Override
    public Advisor save(Advisor advisor) {
        AdvisorJpaEntity entity = advisorMapper.toEntity(advisor);
        AdvisorJpaEntity savedEntity = advisorJpaRepository.save(entity);
        return advisorMapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Advisor> findById(Long id) {
        return advisorJpaRepository.findById(id)
                .map(advisorMapper::toDomain);
    }

    @Override
    public List<Advisor> findAll() {
        return advisorJpaRepository.findAll().stream()
                .map(advisorMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(Long id) {
        advisorJpaRepository.deleteById(id);
    }
}
