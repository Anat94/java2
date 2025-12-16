package com.example.projet_babin_anatole.domain.port.out;

import com.example.projet_babin_anatole.domain.model.Advisor;

import java.util.List;
import java.util.Optional;

/**
 * Output port for Advisor persistence operations.
 */
public interface AdvisorRepositoryPort {

    Advisor save(Advisor advisor);

    Optional<Advisor> findById(Long id);

    List<Advisor> findAll();

    void deleteById(Long id);
}
