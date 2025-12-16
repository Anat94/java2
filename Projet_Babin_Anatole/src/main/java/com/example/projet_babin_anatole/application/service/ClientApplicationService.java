package com.example.projet_babin_anatole.application.service;

import com.example.projet_babin_anatole.domain.exception.BusinessRuleException;
import com.example.projet_babin_anatole.domain.exception.EntityNotFoundException;
import com.example.projet_babin_anatole.domain.model.Advisor;
import com.example.projet_babin_anatole.domain.model.Client;
import com.example.projet_babin_anatole.domain.port.in.ClientUseCase;
import com.example.projet_babin_anatole.domain.port.out.AdvisorRepositoryPort;
import com.example.projet_babin_anatole.domain.port.out.ClientRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Application service implementing Client use cases.
 */
@Service
public class ClientApplicationService implements ClientUseCase {

    private final ClientRepositoryPort clientRepository;
    private final AdvisorRepositoryPort advisorRepository;

    public ClientApplicationService(ClientRepositoryPort clientRepository, 
                                   AdvisorRepositoryPort advisorRepository) {
        this.clientRepository = clientRepository;
        this.advisorRepository = advisorRepository;
    }

    @Override
    public Client createClient(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    @Override
    public Optional<Client> getClientById(Long id) {
        return clientRepository.findById(id);
    }

    @Override
    public Client updateClient(Long id, Client updatedClient) {
        Client existingClient = clientRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Client", id));

        existingClient.setName(updatedClient.getName());
        existingClient.setSurname(updatedClient.getSurname());
        existingClient.setAddress(updatedClient.getAddress());
        existingClient.setPostalCode(updatedClient.getPostalCode());
        existingClient.setCity(updatedClient.getCity());
        existingClient.setPhone(updatedClient.getPhone());

        return clientRepository.save(existingClient);
    }

    @Override
    public void deleteClient(Long id) {
        clientRepository.deleteById(id);
    }

    @Override
    public Client assignAdvisorToClient(Long clientId, Long advisorId) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new EntityNotFoundException("Client", clientId));

        Advisor advisor = advisorRepository.findById(advisorId)
                .orElseThrow(() -> new EntityNotFoundException("Advisor", advisorId));

        if (!advisor.canAcceptNewClient()) {
            throw new BusinessRuleException("This advisor already has the maximum number of clients (10)");
        }

        client.setAdvisorId(advisorId);
        return clientRepository.save(client);
    }
}
