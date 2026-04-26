package com.example.videoclub.Configuracion;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * La anotación @Configuration indica que esta clase contiene configuraciones personalizadas
 * para el comportamiento interno de Spring Boot.
 */
@Configuration
/**
 * Implementar WebMvcConfigurer nos permite "engancharnos" a la configuración web de Spring
 * y modificar aspectos como el CORS, los interceptores o los recursos estáticos.
 */
public class WebConfig implements WebMvcConfigurer {

    /**
     * El método addCorsMappings se encarga de gestionar el CORS (Cross-Origin Resource Sharing).
     * Por seguridad, los navegadores bloquean peticiones que van de un dominio a otro 
     * (ej: de localhost:3000 a localhost:6767). Aquí damos permiso para que eso ocurra.
     */
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        /**
         * addMapping("/api/**"): Aplicamos esta configuración a todas las rutas que empiecen por "/api/".
         */
        registry.addMapping("/api/**")
                /**
                 * allowedOrigins("*"): Permitimos que CUALQUIER origen (cualquier página web) pueda 
                 * consultar nuestra API. En producción, aquí pondríamos solo la URL de nuestro frontend.
                 */
                .allowedOrigins("*")
                /**
                 * allowedMethods: Definimos qué acciones permitimos hacer a los clientes externos.
                 */
                .allowedMethods("GET", "POST", "PUT", "DELETE");
    }
}