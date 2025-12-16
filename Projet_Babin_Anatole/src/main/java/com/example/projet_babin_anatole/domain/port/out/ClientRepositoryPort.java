package com.example.projet_babin_anatole.domain.port.out;

import com.example.projet_babin_anatole.domain.model.Client;

import java.util.List;
import java.util.Optional;

/**
 * Output port for Client persistence operations.
 */
public interface ClientRepositoryPort {

    Client save(Client client);

    Optional<Client> findById(Long id);

    List<Client> findAll();

    void deleteById(Long id);
}
