package org.example.market.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class LoggingAspect {

    // 1. Controllerlar uchun Pointcut
    @Pointcut("execution(* org.example.market.controller.*.*(..))")
    public void controllerMethods() {}

    // 2. Servicelar uchun Pointcut
    @Pointcut("execution(* org.example.market.service.impl.*.*(..))")
    public void serviceMethods() {}

    // --- CONTROLLER LOGI ---
    @Around("controllerMethods()")
    public Object logController(ProceedingJoinPoint joinPoint) throws Throwable {
        log.info("REST REQUEST: {} -> {}",
                joinPoint.getTarget().getClass().getSimpleName(),
                joinPoint.getSignature().getName());
        return joinPoint.proceed();
    }

    // --- SERVICE LOGI (Batafsilroq) ---
    @Around("serviceMethods()")
    public Object logService(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();

        log.info(">>> SERVICE START: {} with args: {}",
                joinPoint.getSignature().getName(),
                joinPoint.getArgs());

        try {
            Object result = joinPoint.proceed();
            long duration = System.currentTimeMillis() - start;
            log.info("<<< SERVICE END: {} (Execution time: {}ms)",
                    joinPoint.getSignature().getName(), duration);
            return result;
        } catch (Exception e) {
            log.error("!!! SERVICE ERROR in {}: {}",
                    joinPoint.getSignature().getName(), e.getMessage());
            throw e;
        }
    }
}
