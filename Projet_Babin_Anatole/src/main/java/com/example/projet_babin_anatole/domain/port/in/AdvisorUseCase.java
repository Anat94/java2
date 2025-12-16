package com.example.projet_babin_anatole.domain.port.in;

import com.example.projet_babin_anatole.domain.model.Advisor;

import java.util.List;

/**
 * Input port (use case) for Advisor operations.
 */
public interface AdvisorUseCase {

    /**
     * Creates a new advisor for an agency.
     */
    Advisor createAdvisor(Advisor advisor, String agencyId);

    /**
     * Lists all advisors.
     */
    List<Advisor> getAllAdvisors();
}
