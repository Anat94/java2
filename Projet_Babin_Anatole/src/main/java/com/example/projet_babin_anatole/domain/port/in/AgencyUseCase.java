package com.example.projet_babin_anatole.domain.port.in;

import com.example.projet_babin_anatole.domain.model.Agency;

import java.util.List;

/**
 * Input port (use case) for Agency operations.
 */
public interface AgencyUseCase {

    /**
     * Creates a new agency.
     */
    Agency createAgency(Agency agency);

    /**
     * Lists all agencies.
     */
    List<Agency> getAllAgencies();
}
