package com.example.Frontend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal de la aplicación Frontend.
 * Aunque el grueso del frontend es HTML/JS, usamos Spring Boot para servir 
 * estas páginas de forma sencilla y organizada.
 */
@SpringBootApplication
public class FrontendApplication {

	/**
	 * Inicia el servidor web (por defecto en el puerto 8080) para mostrar la interfaz al usuario.
	 */
	public static void main(String[] args) {
		SpringApplication.run(FrontendApplication.class, args);
	}

}
