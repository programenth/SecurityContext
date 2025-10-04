package com.propagating.securitycontext;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
public class SecurityContextMain {

	public static void main(String[] args) {
		SpringApplication.run(SecurityContextMain.class, args);
	}

}
