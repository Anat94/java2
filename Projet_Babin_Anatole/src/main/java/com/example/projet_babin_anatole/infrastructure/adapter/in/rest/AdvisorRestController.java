package com.example.projet_babin_anatole.infrastructure.adapter.in.rest;

import com.example.projet_babin_anatole.domain.port.in.AdvisorUseCase;
import com.example.projet_babin_anatole.infrastructure.adapter.in.rest.dto.AdvisorDto;
import com.example.projet_babin_anatole.infrastructure.adapter.in.rest.mapper.AdvisorDtoMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * REST adapter for Advisor operations.
 */
@RestController
@Tag(name = "Gestion des conseillers", description = "Endpoints pour la gestion des conseillers")
@RequestMapping("/advisor")
public class AdvisorRestController {

    private final AdvisorUseCase advisorUseCase;
    private final AdvisorDtoMapper advisorDtoMapper;

    public AdvisorRestController(AdvisorUseCase advisorUseCase, AdvisorDtoMapper advisorDtoMapper) {
        this.advisorUseCase = advisorUseCase;
        this.advisorDtoMapper = advisorDtoMapper;
    }

    @Operation(summary = "Créer un conseiller", description = "Endpoint pour ajouter un conseiller.")
    @ApiResponse(responseCode = "200", description = "Conseiller créé avec succès")
    @PostMapping
    public ResponseEntity<AdvisorDto> createAdvisor(
            @RequestBody AdvisorDto advisorDto, 
            @RequestParam String agenceId) {
        var advisor = advisorUseCase.createAdvisor(advisorDtoMapper.toDomain(advisorDto), agenceId);
        return ResponseEntity.ok(advisorDtoMapper.toDto(advisor));
    }

    @Operation(summary = "Récupérer les conseillers", description = "Endpoint pour récupérer tous les conseillers.")
    @ApiResponse(responseCode = "200", description = "Tous les conseillers")
    @GetMapping
    public ResponseEntity<List<AdvisorDto>> getAllAdvisors() {
        var advisors = advisorUseCase.getAllAdvisors().stream()
                .map(advisorDtoMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(advisors);
    }
}
