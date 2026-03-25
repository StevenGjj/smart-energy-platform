package com.energy.platform.config;

import lombok.extern.slf4j.Slf4j;
// import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;

@Slf4j
@Aspect
@Component
public class LogAspect {

    @Pointcut("execution(* com.energy.platform.controller..*.*(..))")
    public void logPoint() {}

    @Around("logPoint()")
    public Object around(ProceedingJoinPoint join) throws Throwable {
        long start = System.currentTimeMillis();
        String className = join.getTarget().getClass().getName();
        String methodName = join.getSignature().getName();
        
        log.info("【接口开始】{}#{} | 时间：{}", className, methodName, LocalDateTime.now());
        Object result = join.proceed();
        long time = System.currentTimeMillis() - start;
        
        log.info("【接口结束】{}#{} | 耗时：{}ms", className, methodName, time);
        return result;
    }
}