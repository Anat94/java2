package com.example.projet_babin_anatole.application.service;

import com.example.projet_babin_anatole.domain.exception.BusinessRuleException;
import com.example.projet_babin_anatole.domain.model.Agency;
import com.example.projet_babin_anatole.domain.port.in.AgencyUseCase;
import com.example.projet_babin_anatole.domain.port.out.AgencyRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Application service implementing Agency use cases.
 */
@Service
public class AgencyApplicationService implements AgencyUseCase {

    private final AgencyRepositoryPort agencyRepository;

    public AgencyApplicationService(AgencyRepositoryPort agencyRepository) {
        this.agencyRepository = agencyRepository;
    }

    @Override
    public Agency createAgency(Agency agency) {
        if (!agency.isValidIdentification()) {
            throw new BusinessRuleException("Agency identification must be exactly 5 characters");
        }
        return agencyRepository.save(agency);
    }

    @Override
    public List<Agency> getAllAgencies() {
        return agencyRepository.findAll();
    }
}
