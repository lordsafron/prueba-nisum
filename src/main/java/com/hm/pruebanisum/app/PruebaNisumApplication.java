package com.hm.pruebanisum.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class PruebaNisumApplication {

	public static void main(String[] args) {
		SpringApplication.run(PruebaNisumApplication.class, args);
	}

}
