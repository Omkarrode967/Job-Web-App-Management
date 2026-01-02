package com.Omkar.springbootrest.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

// AOP Aspect oriented programming.
@Component
@Aspect
public class LoggingAspect {

    private static final Logger LOGGER = LoggerFactory.getLogger(LoggingAspect.class);

    //return type, class-name.method name, args
    // here AOP concepts are used everytime we call an function from service layer someone other should be able to log all the methods of all cross cutting concerns in different files.
   // aspect is down below before
    @Before("execution(* com.Omkar.springbootrest.service.JobService.getJob(..)) || execution(* com.Omkar.springbootrest.service.JobService.getJob(..))") // this bracket thing is poin cut
    public void logMethodCall(JoinPoint jp){
        LOGGER.info("Method Called " + jp.getSignature().getName());
    }

    @After("execution(* com.Omkar.springbootrest.service.JobService.getJob(..)) || execution(* com.Omkar.springbootrest.service.JobService.getJob(..))") // this bracket thing is poin cut
    public void logMethodExecuted(JoinPoint jp){
        LOGGER.info("Method Executed " + jp.getSignature().getName());
    }

    @AfterThrowing("execution(* com.Omkar.springbootrest.service.JobService.getJob(..)) || execution(* com.Omkar.springbootrest.service.JobService.getJob(..))") // this bracket thing is poin cut
    public void logMethodCrash(JoinPoint jp){
        LOGGER.info("Method has some issues " + jp.getSignature().getName());
    }

    @AfterReturning("execution(* com.Omkar.springbootrest.service.JobService.getJob(..)) || execution(* com.Omkar.springbootrest.service.JobService.getJob(..))") // this bracket thing is poin cut
    public void logMethodExecutedSuccess(JoinPoint jp){
        LOGGER.info("Method executed successfully " + jp.getSignature().getName());
    }


}
