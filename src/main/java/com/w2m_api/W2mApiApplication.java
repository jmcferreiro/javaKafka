package com.w2m_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@EnableCaching
@ComponentScan(basePackages = "com.w2m_api")
public class W2mApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(W2mApiApplication.class, args);
	}

}
