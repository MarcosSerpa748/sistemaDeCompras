package com.marcos.sistemaDeCompras.mains;

import com.marcos.sistemaDeCompras.services.Exibir;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SistemaDeComprasApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(SistemaDeComprasApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		var valor = 6.98;

		valor -= valor*0.1;
		System.out.println(valor);
	}
}
