package com.example.projet_babin_anatole.infrastructure.adapter.in.rest;

import com.example.projet_babin_anatole.domain.port.in.ClientUseCase;
import com.example.projet_babin_anatole.infrastructure.adapter.in.rest.dto.ClientDto;
import com.example.projet_babin_anatole.infrastructure.adapter.in.rest.mapper.ClientDtoMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * REST adapter for Client operations.
 */
@RestController
@Tag(name = "Gestion des Clients", description = "Endpoints pour la gestion des clients")
@RequestMapping("/clients")
public class ClientRestController {

    private final ClientUseCase clientUseCase;
    private final ClientDtoMapper clientDtoMapper;

    public ClientRestController(ClientUseCase clientUseCase, ClientDtoMapper clientDtoMapper) {
        this.clientUseCase = clientUseCase;
        this.clientDtoMapper = clientDtoMapper;
    }

    @Operation(summary = "Créer un client", description = "Endpoint pour ajouter un client.")
    @ApiResponse(responseCode = "200", description = "Client créé avec succès")
    @PostMapping
    public ResponseEntity<ClientDto> createClient(@RequestBody ClientDto clientDto) {
        var client = clientUseCase.createClient(clientDtoMapper.toDomain(clientDto));
        return ResponseEntity.ok(clientDtoMapper.toDto(client));
    }

    @Operation(summary = "Lister tous les clients", description = "Retourne la liste des clients.")
    @ApiResponse(responseCode = "200", description = "Retourne les clients")
    @GetMapping
    public ResponseEntity<List<ClientDto>> getAllClients() {
        var clients = clientUseCase.getAllClients().stream()
                .map(clientDtoMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(clients);
    }

    @Operation(summary = "Récupérer un client", description = "Retourne un client en fonction de son id.")
    @ApiResponse(responseCode = "200", description = "Retourne le client")
    @GetMapping("/{id}")
    public ResponseEntity<ClientDto> getClientById(@PathVariable Long id) {
        return clientUseCase.getClientById(id)
                .map(clientDtoMapper::toDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Modifier un client", description = "Modifie un client en fonction de son id.")
    @ApiResponse(responseCode = "200", description = "Client modifié")
    @PutMapping("/{id}")
    public ResponseEntity<ClientDto> updateClient(@PathVariable Long id, @RequestBody ClientDto clientDto) {
        var client = clientUseCase.updateClient(id, clientDtoMapper.toDomain(clientDto));
        return ResponseEntity.ok(clientDtoMapper.toDto(client));
    }

    @Operation(summary = "Supprimer un client", description = "Supprime un client en fonction de son id.")
    @ApiResponse(responseCode = "200", description = "Client supprimé")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteClient(@PathVariable Long id) {
        clientUseCase.deleteClient(id);
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Affecter un conseiller", description = "Affecter un client à un conseiller")
    @ApiResponse(responseCode = "200", description = "Client affecté")
    @PutMapping("/{clientId}/affect/{advisorId}")
    public ResponseEntity<ClientDto> assignAdvisor(
            @PathVariable Long clientId, 
            @PathVariable Long advisorId) {
        var client = clientUseCase.assignAdvisorToClient(clientId, advisorId);
        return ResponseEntity.ok(clientDtoMapper.toDto(client));
    }
}
