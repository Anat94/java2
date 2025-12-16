package com.example.projet_babin_anatole.infrastructure.adapter.in.rest;

import com.example.projet_babin_anatole.domain.port.in.AccountUseCase;
import com.example.projet_babin_anatole.infrastructure.adapter.in.rest.dto.AccountResponse;
import com.example.projet_babin_anatole.infrastructure.adapter.in.rest.dto.TransferRequest;
import com.example.projet_babin_anatole.infrastructure.adapter.in.rest.mapper.AccountDtoMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * REST adapter for Account operations.
 */
@RestController
@Tag(name = "Gestion des comptes", description = "Endpoints pour la gestion des comptes")
@RequestMapping("/accounts")
public class AccountRestController {

    private final AccountUseCase accountUseCase;
    private final AccountDtoMapper accountDtoMapper;

    public AccountRestController(AccountUseCase accountUseCase, AccountDtoMapper accountDtoMapper) {
        this.accountUseCase = accountUseCase;
        this.accountDtoMapper = accountDtoMapper;
    }

    @Operation(summary = "Créer un compte courant", description = "Endpoint pour ajouter un compte courant.")
    @ApiResponse(responseCode = "200", description = "Compte courant créé avec succès")
    @PostMapping("/courant")
    public ResponseEntity<AccountResponse> createCourantAccount(
            @RequestParam Long clientId, 
            @RequestParam Double pay) {
        var account = accountUseCase.createCourantAccount(clientId, pay);
        return ResponseEntity.ok(accountDtoMapper.toResponse(account));
    }

    @Operation(summary = "Créer un compte epargne", description = "Endpoint pour ajouter un compte epargne.")
    @ApiResponse(responseCode = "200", description = "Compte epargne créé avec succès")
    @PostMapping("/epargne")
    public ResponseEntity<AccountResponse> createEpargneAccount(
            @RequestParam Long clientId, 
            @RequestParam Double pay) {
        var account = accountUseCase.createEpargneAccount(clientId, pay);
        return ResponseEntity.ok(accountDtoMapper.toResponse(account));
    }

    @Operation(summary = "Liste tous les comptes", description = "Endpoint pour lister les comptes.")
    @ApiResponse(responseCode = "200", description = "Liste des comptes")
    @GetMapping
    public ResponseEntity<List<AccountResponse>> getAllAccounts() {
        var accounts = accountUseCase.getAllAccounts().stream()
                .map(accountDtoMapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(accounts);
    }

    @Operation(summary = "Effectuer un virement", description = "Endpoint pour effectuer un virement entre comptes.")
    @ApiResponse(responseCode = "200", description = "Virement effectué avec succès")
    @PostMapping("/payment")
    public ResponseEntity<String> performTransfer(@RequestBody TransferRequest request) {
        accountUseCase.performTransfer(request.getSourceId(), request.getDestId(), request.getAmount());
        return ResponseEntity.ok("Virement effectué avec succès !");
    }

    @Operation(summary = "Réaliser un audit", description = "Endpoint pour faire un audit des comptes dangereux")
    @ApiResponse(responseCode = "200", description = "Audit effectué")
    @GetMapping("/audit")
    public ResponseEntity<List<AccountResponse>> auditDangerousAccounts() {
        var accounts = accountUseCase.auditDangerousAccounts().stream()
                .map(accountDtoMapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(accounts);
    }
}
