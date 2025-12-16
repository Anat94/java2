package com.example.projet_babin_anatole.infrastructure.adapter.out.persistence;

import com.example.projet_babin_anatole.domain.model.Agency;
import com.example.projet_babin_anatole.domain.port.out.AgencyRepositoryPort;
import com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.entity.AgencyJpaEntity;
import com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.mapper.AgencyMapper;
import com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.repository.AgencyJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Persistence adapter implementing AgencyRepositoryPort.
 */
@Component
public class AgencyPersistenceAdapter implements AgencyRepositoryPort {

    private final AgencyJpaRepository agencyJpaRepository;
    private final AgencyMapper agencyMapper;

    public AgencyPersistenceAdapter(AgencyJpaRepository agencyJpaRepository, 
                                   AgencyMapper agencyMapper) {
        this.agencyJpaRepository = agencyJpaRepository;
        this.agencyMapper = agencyMapper;
    }

    @Override
    public Agency save(Agency agency) {
        AgencyJpaEntity entity = agencyMapper.toEntity(agency);
        AgencyJpaEntity savedEntity = agencyJpaRepository.save(entity);
        return agencyMapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Agency> findById(String id) {
        return agencyJpaRepository.findById(id)
                .map(agencyMapper::toDomain);
    }

    @Override
    public List<Agency> findAll() {
        return agencyJpaRepository.findAll().stream()
                .map(agencyMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(String id) {
        agencyJpaRepository.deleteById(id);
    }
}
