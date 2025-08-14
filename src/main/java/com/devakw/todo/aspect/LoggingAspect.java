package com.devakw.todo.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
    @Before("execution(* com.dev-akw.todo.service.*.*(..))")
    public void logBeforeServiceMethod(JoinPoint joinPoint) {
        System.out.println("Avant : " + joinPoint.getSignature().getName());
    }

    @AfterReturning(pointcut = "execution(* com.dev-akw.todo.service.*.*(..))", returning = "result")
    public void logAfterServiceMethod(JoinPoint joinPoint, Object result) {
        System.out.println("Après : " + joinPoint.getSignature().getName() +
                " -> Result : " + result);
    }
}
