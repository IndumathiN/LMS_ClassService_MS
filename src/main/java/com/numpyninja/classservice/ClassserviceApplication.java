package com.numpyninja.classservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.numpyninja.classservice")
public class ClassserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ClassserviceApplication.class, args);
	}

}
