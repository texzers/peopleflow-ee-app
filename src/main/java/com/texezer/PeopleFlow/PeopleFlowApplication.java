package com.texezer.PeopleFlow;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@EnableCaching
@SpringBootApplication
public class PeopleFlowApplication {

	public static void main(String[] args) {
		SpringApplication.run(PeopleFlowApplication.class, args);
	}

}
