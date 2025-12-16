package com.example.projet_babin_anatole.infrastructure.adapter.out.persistence;

import com.example.projet_babin_anatole.domain.model.Client;
import com.example.projet_babin_anatole.domain.port.out.ClientRepositoryPort;
import com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.entity.ClientJpaEntity;
import com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.mapper.ClientMapper;
import com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.repository.ClientJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Persistence adapter implementing ClientRepositoryPort.
 */
@Component
public class ClientPersistenceAdapter implements ClientRepositoryPort {

    private final ClientJpaRepository clientJpaRepository;
    private final ClientMapper clientMapper;

    public ClientPersistenceAdapter(ClientJpaRepository clientJpaRepository, 
                                   ClientMapper clientMapper) {
        this.clientJpaRepository = clientJpaRepository;
        this.clientMapper = clientMapper;
    }

    @Override
    public Client save(Client client) {
        ClientJpaEntity entity = clientMapper.toEntity(client);
        ClientJpaEntity savedEntity = clientJpaRepository.save(entity);
        return clientMapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Client> findById(Long id) {
        return clientJpaRepository.findById(id)
                .map(clientMapper::toDomain);
    }

    @Override
    public List<Client> findAll() {
        return clientJpaRepository.findAll().stream()
                .map(clientMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(Long id) {
        clientJpaRepository.deleteById(id);
    }
}
