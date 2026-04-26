package com.example.videoclub;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Esta es la clase principal que arranca el Backend de la aplicación Spring Boot.
 * La anotación @SpringBootApplication es "mágica" y hace tres cosas:
 * 1. @Configuration: Indica que esta clase puede definir beans (objetos gestionados por Spring).
 * 2. @EnableAutoConfiguration: Le dice a Spring que configure automáticamente la app basándose en las librerías del proyecto (ej: si ve JPA, configura la base de datos).
 * 3. @ComponentScan: Busca otras anotaciones como @RestController o @Service en los paquetes de alrededor para activarlas.
 */
@SpringBootApplication
public class videoclub {

	/**
	 * El método main es el punto de entrada estándar de cualquier programa Java.
	 * @param args Argumentos de línea de comandos.
	 */
	public static void main(String[] args) {
		/**
		 * SpringApplication.run() lanza la aplicación, arranca el servidor web interno (Tomcat)
		 * y prepara todo el ecosistema de Spring para que la API funcione.
		 */
		SpringApplication.run(videoclub.class, args);
	}

}
