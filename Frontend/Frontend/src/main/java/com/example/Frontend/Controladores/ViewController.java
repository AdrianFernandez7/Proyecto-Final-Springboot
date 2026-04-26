package com.example.Frontend.Controladores;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Este es un Controlador de Vistas (@Controller).
 * A diferencia del RestController del backend, este no devuelve datos JSON,
 * sino que devuelve el nombre de un archivo HTML (usando Thymeleaf) para que el navegador lo dibuje.
 * Todos estos archivos HTML se encuentran en "src/main/resources/templates".
 */
@Controller
public class ViewController {

    /**
     * Sirve la página principal (Home).
     * URL: http://localhost:8080/
     * @return Retorna "index", lo que hace que Spring busque el archivo "index.html".
     */
    @GetMapping("/")
    public String index() {
        return "index";
    }

    /**
     * Sirve la página de gestión/administración de inventario.
     * URL: http://localhost:8080/ajustes
     */
    @GetMapping("/ajustes")
    public String ajustes() {
        return "ajustes";
    }

    /**
     * Sirve el formulario para añadir o editar productos.
     * URL: http://localhost:8080/formulario
     */
    @GetMapping("/formulario")
    public String formulario() {
        return "formulario";
    }

    /**
     * Sirve la página de detalles de un producto.
     * URL: http://localhost:8080/detalle/{id}
     */
    @GetMapping("/detalle/{id}")
    public String detalle() {
        return "detalle";
    }

    /**
     * Sirve la página de currículum del desarrollador.
     * URL: http://localhost:8080/micv
     */
    @GetMapping("/micv")
    public String micv() {
        return "micv";
    }
}