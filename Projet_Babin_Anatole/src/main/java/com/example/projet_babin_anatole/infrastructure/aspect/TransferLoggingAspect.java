package com.example.projet_babin_anatole.infrastructure.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * Aspect for logging transfer operations.
 */
@Aspect
@Component
public class TransferLoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(TransferLoggingAspect.class);

    @Around("execution(* com.example.projet_babin_anatole.application.service.AccountApplicationService.performTransfer(..))")
    public Object logTransfer(ProceedingJoinPoint joinPoint) throws Throwable {
        Object[] args = joinPoint.getArgs();
        Long sourceId = (Long) args[0];
        Long destId = (Long) args[1];
        Double amount = (Double) args[2];

        logger.info("=== DÉBUT DU VIREMENT ===");
        logger.info("Compte source: {}", sourceId);
        logger.info("Compte destination: {}", destId);
        logger.info("Montant: {} €", amount);

        try {
            Object result = joinPoint.proceed();
            logger.info("=== VIREMENT RÉUSSI ===");
            return result;
        } catch (Exception e) {
            logger.error("=== ÉCHEC DU VIREMENT ===");
            logger.error("Erreur: {}", e.getMessage());
            throw e;
        }
    }
}
