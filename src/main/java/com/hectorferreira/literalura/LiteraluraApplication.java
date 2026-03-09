package com.hectorferreira.literalura;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.hectorferreira.literalura.principal.Principal;
import com.hectorferreira.literalura.repository.AutorRepository;

@SpringBootApplication
public class LiteraluraApplication implements CommandLineRunner {

	@Autowired
	private AutorRepository autorRepository; // Inyectamos el repositorio aquí

	public static void main(String[] args) {
		SpringApplication.run(LiteraluraApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		// Pasamos el repositorio al crear Principal
		Principal principal = new Principal(autorRepository);
		principal.mostrarMenu();
	}
}