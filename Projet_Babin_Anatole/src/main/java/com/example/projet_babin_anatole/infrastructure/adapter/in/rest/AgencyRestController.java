package com.example.projet_babin_anatole.infrastructure.adapter.in.rest;

import com.example.projet_babin_anatole.domain.port.in.AgencyUseCase;
import com.example.projet_babin_anatole.infrastructure.adapter.in.rest.dto.AgencyDto;
import com.example.projet_babin_anatole.infrastructure.adapter.in.rest.mapper.AgencyDtoMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * REST adapter for Agency operations.
 */
@RestController
@Tag(name = "Gestion des agences", description = "Endpoints pour la gestion des agences")
@RequestMapping("/agencies")
public class AgencyRestController {

    private final AgencyUseCase agencyUseCase;
    private final AgencyDtoMapper agencyDtoMapper;

    public AgencyRestController(AgencyUseCase agencyUseCase, AgencyDtoMapper agencyDtoMapper) {
        this.agencyUseCase = agencyUseCase;
        this.agencyDtoMapper = agencyDtoMapper;
    }

    @Operation(summary = "Créer une agence", description = "Endpoint pour créer une agence")
    @ApiResponse(responseCode = "200", description = "Agence créée avec succès")
    @PostMapping
    public ResponseEntity<AgencyDto> createAgency(@RequestBody AgencyDto agencyDto) {
        var agency = agencyUseCase.createAgency(agencyDtoMapper.toDomain(agencyDto));
        return ResponseEntity.ok(agencyDtoMapper.toDto(agency));
    }

    @Operation(summary = "Liste des agences", description = "Endpoint pour lister les agences")
    @ApiResponse(responseCode = "200", description = "Agences listées avec succès")
    @GetMapping
    public ResponseEntity<List<AgencyDto>> getAllAgencies() {
        var agencies = agencyUseCase.getAllAgencies().stream()
                .map(agencyDtoMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(agencies);
    }
}
