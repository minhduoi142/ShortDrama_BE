package com.example.phimnganchill;

import jakarta.annotation.PostConstruct;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PhimnganchillApplication {

	public static void main(String[] args) {
		SpringApplication.run(PhimnganchillApplication.class, args);
	}

	@PostConstruct
	public void testEnv() {
		System.out.println("GG_CLIENT_ID = " + System.getenv("GG_CLIENT_ID"));
		System.out.println("GG_CLIENT_SECRET = " + System.getenv("GG_CLIENT_SECRET"));
	}
}
