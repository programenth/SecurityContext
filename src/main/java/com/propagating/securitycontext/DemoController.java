package com.propagating.securitycontext;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {
    private final MyAsyncService myAsyncService;

    public DemoController(MyAsyncService myAsyncService) {
        this.myAsyncService = myAsyncService;
    }

    @GetMapping
    public String asyncCall() {
        myAsyncService.securedAsyncTask1();
        myAsyncService.securedAsyncTask2();

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        myAsyncService.securedAsyncTask3(authentication);

        return "Tasks submitted!";
    }
}
