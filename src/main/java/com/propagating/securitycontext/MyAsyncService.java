package com.propagating.securitycontext;

import org.springframework.scheduling.annotation.Async;
import org.springframework.security.core.Authentication;

public interface MyAsyncService {
    @Async("executorWithSecurityContext")
    public void securedAsyncTask1();

    @Async("threadPoolTaskExecutor")
    public void securedAsyncTask2();

    @Async("threadPoolTaskExecutor")
    public void securedAsyncTask3(Authentication authentication);
}
