package tn.esprit.autoloc.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * Aspect de journalisation pour la couche Service du projet AutoLoc.
 *
 * Cet aspect applique différents types d'Advice (@Before, @AfterReturning,
 * @AfterThrowing, @After, @Around) sur toutes les méthodes de la couche Service
 * afin d'afficher des informations dans les logs.
 */
@Aspect
@Component
public class ServiceLoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(ServiceLoggingAspect.class);

    /**
     * Pointcut qui cible toutes les méthodes de toutes les classes du package
     * tn.esprit.autoloc.service (interfaces et implémentations).
     * Seules les implémentations concrètes (annotées @Service) seront réellement
     * interceptées à l'exécution par Spring AOP.
     */
    @Pointcut("execution(* tn.esprit.autoloc.service.*.*(..))")
    public void serviceLayerMethods() {
    }

    /**
     * Advice @Before : s'exécute avant l'entrée dans la méthode cible.
     * Permet de journaliser l'appel de la méthode et ses arguments.
     */
    @Before("serviceLayerMethods()")
    public void logBefore(JoinPoint joinPoint) {
        logger.info("[AOP @Before] Appel de la méthode : {}.{} avec des arguments : {}",
                joinPoint.getSignature().getDeclaringTypeName(),
                joinPoint.getSignature().getName(),
                java.util.Arrays.toString(joinPoint.getArgs()));
    }

    /**
     * Advice @AfterReturning : s'exécute après le retour normal de la méthode cible.
     * Permet de journaliser la valeur de retour de la méthode.
     *
     * @param result la valeur retournée par la méthode
     */
    @AfterReturning(pointcut = "serviceLayerMethods()", returning = "result")
    public void logAfterReturning(JoinPoint joinPoint, Object result) {
        logger.info("[AOP @AfterReturning] La méthode {}.{} a retourné : {}",
                joinPoint.getSignature().getDeclaringTypeName(),
                joinPoint.getSignature().getName(),
                result);
    }

    /**
     * Advice @AfterThrowing : s'exécute lorsque la méthode cible lève une exception.
     * Permet de journaliser l'exception levée.
     *
     * @param exception l'exception levée par la méthode
     */
    @AfterThrowing(pointcut = "serviceLayerMethods()", throwing = "exception")
    public void logAfterThrowing(JoinPoint joinPoint, Throwable exception) {
        logger.error("[AOP @AfterThrowing] La méthode {}.{} a levé une exception : {}",
                joinPoint.getSignature().getDeclaringTypeName(),
                joinPoint.getSignature().getName(),
                exception.getMessage(), exception);
    }

    /**
     * Advice @After : s'exécute après l'exécution de la méthode cible,
     * qu'elle se termine normalement ou par une exception.
     * Permet de journaliser la fin de l'exécution.
     */
    @After("serviceLayerMethods()")
    public void logAfter(JoinPoint joinPoint) {
        logger.info("[AOP @After] Fin de l'exécution de la méthode : {}.{}",
                joinPoint.getSignature().getDeclaringTypeName(),
                joinPoint.getSignature().getName());
    }

    /**
     * Advice @Around : s'exécute autour de la méthode cible.
     * Permet de contrôler le flux d'exécution (proceed) et de mesurer le temps
     * d'exécution de la méthode.
     *
     * @return le résultat de la méthode cible
     * @throws Throwable si la méthode cible lève une exception
     */
    @Around("serviceLayerMethods()")
    public Object logAround(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();

        logger.info("[AOP @Around] Début de l'exécution de : {}.{}",
                joinPoint.getSignature().getDeclaringTypeName(),
                joinPoint.getSignature().getName());

        Object result;
        try {
            result = joinPoint.proceed();
            long endTime = System.currentTimeMillis();
            long executionTime = endTime - startTime;

            logger.info("[AOP @Around] Fin réussie de : {}.{} en {} ms",
                    joinPoint.getSignature().getDeclaringTypeName(),
                    joinPoint.getSignature().getName(),
                    executionTime);

            return result;
        } catch (Throwable ex) {
            long endTime = System.currentTimeMillis();
            long executionTime = endTime - startTime;

            logger.error("[AOP @Around] Erreur dans : {}.{} après {} ms : {}",
                    joinPoint.getSignature().getDeclaringTypeName(),
                    joinPoint.getSignature().getName(),
                    executionTime,
                    ex.getMessage(), ex);

            throw ex;
        }
    }
}
