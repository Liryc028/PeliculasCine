package com.mx.PeliculasCine;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;

@SpringBootApplication
@EntityScan(basePackages = "com.mx.PeliculasCine.Dominio")
public class PeliculasCineApplication {

	public static void main(String[] args) {
		SpringApplication.run(PeliculasCineApplication.class, args);
	}

}
