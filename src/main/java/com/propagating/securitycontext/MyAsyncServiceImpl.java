package com.propagating.securitycontext;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class MyAsyncServiceImpl implements MyAsyncService {

    @Override
    public void securedAsyncTask1() {
        Authentication auth = SecurityContextHolder.getContext()
          .getAuthentication();
        System.out.println("Thread " + Thread.currentThread()
          .getName() + " ::🔐 Auth in async1: " + (auth != null ? auth.getName() : "null"));
    }

    @Override
    public void securedAsyncTask2() {
        Authentication auth = SecurityContextHolder.getContext()
          .getAuthentication();
        System.out.println("Thread " + Thread.currentThread()
          .getName() + " ::🔐 Auth in async2: " + (auth != null ? auth.getName() : "null"));
    }

    @Override
    public void securedAsyncTask3(Authentication authentication) {
        System.out.println("Thread " + Thread.currentThread()
          .getName() + " ::🔐 Auth in async3: " + (authentication != null ? authentication.getName() : "null"));
    }
}
