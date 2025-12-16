package com.example.projet_babin_anatole.infrastructure.adapter.in.rest.mapper;

import com.example.projet_babin_anatole.domain.model.Account;
import com.example.projet_babin_anatole.domain.model.AccountCourant;
import com.example.projet_babin_anatole.domain.model.AccountEpargne;
import com.example.projet_babin_anatole.infrastructure.adapter.in.rest.dto.AccountResponse;
import org.springframework.stereotype.Component;

/**
 * Mapper for Account domain <-> DTO conversion.
 */
@Component
public class AccountDtoMapper {

    public AccountResponse toResponse(Account domain) {
        if (domain == null) {
            return null;
        }

        AccountResponse response = new AccountResponse();
        response.setId(domain.getId());
        response.setAccountNumber(domain.getAccountNumber());
        response.setBalance(domain.getBalance());
        response.setOpenDate(domain.getOpenDate());
        response.setClientId(domain.getClientId());
        response.setAccountType(domain.getAccountType());

        if (domain instanceof AccountCourant courant) {
            response.setOverdraft(courant.getOverdraft());
        } else if (domain instanceof AccountEpargne epargne) {
            response.setRemunerationRate(epargne.getRemunerationRate());
        }

        return response;
    }
}
