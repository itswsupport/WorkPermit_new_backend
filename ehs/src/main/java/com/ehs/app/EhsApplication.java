package com.ehs.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling	
public class EhsApplication {

	public static void main(String[] args) {
		SpringApplication.run(EhsApplication.class, args);
	}

}
