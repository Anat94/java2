package com.example.projet_babin_anatole.application.service;

import com.example.projet_babin_anatole.domain.exception.EntityNotFoundException;
import com.example.projet_babin_anatole.domain.model.Advisor;
import com.example.projet_babin_anatole.domain.port.in.AdvisorUseCase;
import com.example.projet_babin_anatole.domain.port.out.AdvisorRepositoryPort;
import com.example.projet_babin_anatole.domain.port.out.AgencyRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Application service implementing Advisor use cases.
 */
@Service
public class AdvisorApplicationService implements AdvisorUseCase {

    private final AdvisorRepositoryPort advisorRepository;
    private final AgencyRepositoryPort agencyRepository;

    public AdvisorApplicationService(AdvisorRepositoryPort advisorRepository, 
                                    AgencyRepositoryPort agencyRepository) {
        this.advisorRepository = advisorRepository;
        this.agencyRepository = agencyRepository;
    }

    @Override
    public Advisor createAdvisor(Advisor advisor, String agencyId) {
        // Verify agency exists
        agencyRepository.findById(agencyId)
                .orElseThrow(() -> new EntityNotFoundException("Agency", agencyId));

        advisor.setAgencyId(agencyId);
        return advisorRepository.save(advisor);
    }

    @Override
    public List<Advisor> getAllAdvisors() {
        return advisorRepository.findAll();
    }
}
