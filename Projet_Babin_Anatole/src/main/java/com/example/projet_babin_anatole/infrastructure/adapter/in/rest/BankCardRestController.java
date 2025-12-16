package com.example.projet_babin_anatole.infrastructure.adapter.in.rest;

import com.example.projet_babin_anatole.domain.model.CardType;
import com.example.projet_babin_anatole.domain.port.in.BankCardUseCase;
import com.example.projet_babin_anatole.infrastructure.adapter.in.rest.dto.BankCardDto;
import com.example.projet_babin_anatole.infrastructure.adapter.in.rest.mapper.BankCardDtoMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * REST adapter for BankCard operations.
 */
@RestController
@Tag(name = "Gestion des CB", description = "Endpoints pour la gestion des cartes bancaires")
@RequestMapping("/cards")
public class BankCardRestController {

    private final BankCardUseCase bankCardUseCase;
    private final BankCardDtoMapper bankCardDtoMapper;

    public BankCardRestController(BankCardUseCase bankCardUseCase, BankCardDtoMapper bankCardDtoMapper) {
        this.bankCardUseCase = bankCardUseCase;
        this.bankCardDtoMapper = bankCardDtoMapper;
    }

    @Operation(summary = "Attribuer une carte", description = "Endpoint pour attribuer une carte à un client.")
    @ApiResponse(responseCode = "200", description = "CB attribuée avec succès")
    @PostMapping
    public ResponseEntity<BankCardDto> issueCard(
            @RequestParam Long clientId, 
            @RequestParam CardType type) {
        var card = bankCardUseCase.issueCard(clientId, type);
        return ResponseEntity.ok(bankCardDtoMapper.toDto(card));
    }

    @Operation(summary = "Lister les cartes", description = "Endpoint pour lister les cartes bancaires.")
    @ApiResponse(responseCode = "200", description = "Liste des CB")
    @GetMapping
    public ResponseEntity<List<BankCardDto>> getAllCards() {
        var cards = bankCardUseCase.getAllCards().stream()
                .map(bankCardDtoMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(cards);
    }
}
