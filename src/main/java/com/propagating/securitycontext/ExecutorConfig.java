package com.propagating.securitycontext;

import java.util.concurrent.Executor;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.security.concurrent.DelegatingSecurityContextExecutor;

@Configuration
@EnableAsync
public class ExecutorConfig {

    @Bean(name = "executorWithSecurityContext")
    public Executor taskExecutor1() {
        ThreadPoolTaskExecutor delegateExecutor = new ThreadPoolTaskExecutor();
        delegateExecutor.setCorePoolSize(5);
        delegateExecutor.setThreadNamePrefix("Secure-Async-");
        delegateExecutor.initialize();
        return new DelegatingSecurityContextExecutor(delegateExecutor);
    }

    @Bean(name = "threadPoolTaskExecutor")
    public Executor taskExecutor2() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(5);
        executor.setThreadNamePrefix("Unsecure-Async-");
        executor.initialize();
        return executor;
    }
}
