package com.example.projet_babin_anatole.domain.port.out;

import com.example.projet_babin_anatole.domain.model.Agency;

import java.util.List;
import java.util.Optional;

/**
 * Output port for Agency persistence operations.
 */
public interface AgencyRepositoryPort {

    Agency save(Agency agency);

    Optional<Agency> findById(String id);

    List<Agency> findAll();

    void deleteById(String id);
}
