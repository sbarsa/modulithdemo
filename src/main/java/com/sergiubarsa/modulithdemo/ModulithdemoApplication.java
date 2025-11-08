package com.sergiubarsa.modulithdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class ModulithdemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(ModulithdemoApplication.class, args);
	}



}
