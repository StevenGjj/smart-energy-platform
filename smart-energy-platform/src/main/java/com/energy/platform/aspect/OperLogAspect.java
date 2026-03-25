package com.energy.platform.aspect;

import com.energy.platform.annotation.Log;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class OperLogAspect {

    @Pointcut("@annotation(com.energy.platform.annotation.Log)")
    public void logPoint() {}

    @After("logPoint()")
    public void saveLog(JoinPoint join, Log log) {
        // 这里可存入sys_log表
        String desc = log.value();
        String method = join.getSignature().getName();
        System.out.println("【操作日志】" + desc + " | 方法：" + method);
    }
}
