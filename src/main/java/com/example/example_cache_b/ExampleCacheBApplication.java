package com.example.example_cache_b;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@EnableCaching
@SpringBootApplication
public class ExampleCacheBApplication {

	public static void main(String[] args) {
		SpringApplication.run(ExampleCacheBApplication.class, args);
	}

}
