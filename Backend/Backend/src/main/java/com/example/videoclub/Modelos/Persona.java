package com.example.videoclub.Modelos;

/**
 * Clase POJO (Plain Old Java Object) que representa a una persona o desarrollador.
 * 
 * ¿POR QUÉ EXISTE ESTA CLASE?
 * A diferencia de la clase "Producto", esta clase no está marcada con @Entity.
 * Esto significa que NO se guarda en la base de datos MySQL de forma automática.
 * Se utiliza simplemente para agrupar datos de texto (como los de un CV) en un solo objeto Java.
 */
public class Persona {
    
    // ATRIBUTOS (CAMPOS): Guardan la información básica de la persona.
    // Los inicializamos con valores por defecto para que siempre tengan contenido.
    private String nombre = "Adrián";
    private String apellidos = "Tu Apellido";
    private String titulo = "Desarrollador Java Spring Boot";
    private String experiencia = "Experto en tiendas TechShop y APIs REST con Spring Boot";

    /**
     * MÉTODO GETTER: Permite que otras clases (como un Controlador) lean el nombre.
     * Al ser el atributo 'private', necesitamos este método 'public' para acceder a él.
     * @return El nombre almacenado en la variable.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Getter para los apellidos.
     * @return Los apellidos de la persona.
     */
    public String getApellidos() {
        return apellidos;
    }

    /**
     * Getter para el título profesional o cargo.
     * @return El cargo actual del desarrollador.
     */
    public String getTitulo() {
        return titulo;
    }

    /**
     * Getter para la descripción detallada de la experiencia.
     * @return Un resumen de la carrera profesional.
     */
    public String getExperiencia() {
        return experiencia;
    }
}