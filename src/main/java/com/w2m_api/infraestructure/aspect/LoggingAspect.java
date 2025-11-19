package com.w2m_api.infraestructure.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    @Pointcut("execution(* com.w2m_api.application.usecase.GetSpaceshipByIdUseCase.execute(..))")
    public void findByIdPointcut() {
        // Definimos el punto de corte en el método execute de GetSpaceshipByIdUseCase
    }

    @Before("findByIdPointcut() && args(id)")
    public void logIfNegativeId(JoinPoint joinPoint, Long id) {
        if (id < 0) {
            logger.warn("Se ha intentado buscar una nave con un ID negativo: {}", id);
        }
    }

}
