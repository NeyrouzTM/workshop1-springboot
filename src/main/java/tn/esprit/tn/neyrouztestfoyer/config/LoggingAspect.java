package tn.esprit.tn.neyrouztestfoyer.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Component
@Aspect
@Slf4j
public class LoggingAspect {
    @Before("execution(* tn.esprit.tn.neyrouztestfoyer.services.*.*(..))")
    public void logMethodEntry( JoinPoint joinPoint) {
        String name = joinPoint.getSignature().getName();
     //   log.info("Debut methode  {} : ", name);
    }
    @After("execution(* tn.esprit.tn.neyrouztestfoyer.services.*.*(..))")
    public void logMethodAfter(JoinPoint joinPoint) {
        String name = joinPoint.getSignature().getName();
     //   log.info("Out of method with: " + name + " : ");
    }
    @AfterReturning("execution(* tn.esprit.tn.neyrouztestfoyer.services.*.*(..))")
    public void logMethodAfterReturning(JoinPoint joinPoint) {
        String name = joinPoint.getSignature().getName();
      //  log.info("Out of method with Values: " + name + " : ");
    }
    @AfterThrowing("execution(* tn.esprit..tn.neyrouztestfoyer.services.*.*(..))")
    public void logMethodAfterThrowing(JoinPoint joinPoint) {
        String name = joinPoint.getSignature().getName();
     //   log.info("Out of method with Error: " + name + " : ");
    }

}
