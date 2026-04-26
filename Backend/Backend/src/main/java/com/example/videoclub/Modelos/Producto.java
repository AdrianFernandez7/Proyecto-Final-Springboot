package com.example.videoclub.Modelos;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

/**
 * La anotación @Entity indica que esta clase es una Entidad de JPA (Java Persistence API).
 * Representa una tabla en la base de datos llamada "Producto". 
 * Cada objeto de esta clase será una fila en la tabla.
 */
@Entity 
/**
 * @Data es una anotación de Lombok que genera automáticamente:
 * - Getters y Setters para todos los campos.
 * - Método toString(), equals() y hashCode().
 * - Un constructor con todos los campos obligatorios.
 * Esto nos ahorra mucho código "repetitivo".
 */
@Data 
public class Producto {

    /**
     * @Id marca este campo como la Clave Primaria (Primary Key) de la tabla.
     */
    @Id 
    /**
     * @GeneratedValue define la estrategia para generar el ID. 
     * IDENTITY significa que la base de datos se encarga de autoincrementarlo (1, 2, 3...).
     */
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Identificador único del producto.

    private String nombre; // Nombre del producto (ej: PS5, Elden Ring).

    private String tipo; // Categoría del producto (ej: Consola, Videojuego, Accesorio).

    private Double precio; // Precio de venta al público en formato decimal.

    private String descripcion; // Una breve explicación de qué es el producto.

    private String imagen; // Cadena de texto que guarda la URL o ruta de la imagen del producto.
}