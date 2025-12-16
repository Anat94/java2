package com.example.projet_babin_anatole.domain.port.in;

import com.example.projet_babin_anatole.domain.model.Client;

import java.util.List;
import java.util.Optional;

/**
 * Input port (use case) for Client operations.
 */
public interface ClientUseCase {

    /**
     * Creates a new client.
     */
    Client createClient(Client client);

    /**
     * Lists all clients.
     */
    List<Client> getAllClients();

    /**
     * Gets a client by ID.
     */
    Optional<Client> getClientById(Long id);

    /**
     * Updates a client.
     */
    Client updateClient(Long id, Client client);

    /**
     * Deletes a client.
     */
    void deleteClient(Long id);

    /**
     * Assigns an advisor to a client.
     */
    Client assignAdvisorToClient(Long clientId, Long advisorId);
}
