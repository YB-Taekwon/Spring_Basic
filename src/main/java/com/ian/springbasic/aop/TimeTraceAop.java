package com.ian.springbasic.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect // 해당 클래스가 AOP 공통 관심사를 담고있는 애스펙트임을 선언
@Component
public class TimeTraceAop {

    // @Around(...): AOP 적용 범위를 정하는 적용 조건
    @Around("execution(* com.ian.springbasic..*(..))")
    public Object execute(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        System.out.println("[START]: " + joinPoint.toString());

        try {
            return joinPoint.proceed();
        } finally {
            long finish = System.currentTimeMillis();
            long timeMs = finish - start;
            System.out.println("[FINISH]: " + joinPoint.toString() + " " + timeMs + " ms");
        }
    }
}
