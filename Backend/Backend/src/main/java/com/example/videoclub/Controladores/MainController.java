package com.example.videoclub.Controladores;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.videoclub.Modelos.Producto;
import com.example.videoclub.Servicios.ProductoService;

/**
 * Esta clase es un Controlador REST (RestController).
 * Su función principal es recibir las peticiones HTTP (GET, POST, PUT, DELETE)
 * que vienen desde el cliente (por ejemplo, tu frontend en React/Angular/Vue) y
 * decidir
 * qué hacer con ellas. Actúa como intermediario entre el cliente y la lógica de
 * negocio (Servicio).
 */
@RestController // Indica a Spring que esta clase manejará peticiones web y que las respuestas
                // se enviarán directamente en formato JSON (sin renderizar HTML).

@RequestMapping("/api") // Define una ruta base común para este controlador. Todas las URLs empezarán
                        // por "/api".
@CrossOrigin(origins = "*") // Permite que otros dominios (ej: tu frontend en localhost:5173 o 3000) hagan
                            // peticiones al backend sin ser bloqueados por seguridad (CORS). "*" permite
                            // todos.
public class MainController {

    /**
     * @Autowired es la "Inyección de dependencias" de Spring.
     *            En lugar de crear nosotros un objeto ProductoService con "new
     *            ProductoService()",
     *            Spring lo crea por nosotros y nos lo presta.
     *            Usamos el "service" para decirle qué operaciones hacer en la Base
     *            de Datos.
     */
    @Autowired
    private ProductoService service;

    /**
     * @GetMapping("/productos") mapea las peticiones HTTP de tipo GET a la ruta
     * "/api/productos".
     * Se utiliza para pedir información, en este caso: obtener todos los productos.
     * 
     * @return Retorna una Lista de objetos Producto. Spring la convierte a JSON
     *         automáticamente para el Frontend.
     */

    @GetMapping("/productos")
    public List<Producto> listar() {
        return service.listarTodos(); // Llama al servicio para que nos traiga todo de la base de datos.
    }

    /**
     * @GetMapping("/productos/{id}") mapea peticiones GET incluyendo una variable
     * en la ruta ('id').
     * Sirve para buscar un producto en específico por su identificador único (ID).
     * 
     * @PathVariable Long id: Le dice a Spring que extraiga el valor de "{id}" de la
     *               URL (ej: /api/productos/5)
     *               y se lo asigne a la variable 'id'.
     */
    @GetMapping("/productos/{id}")
    public Producto obtener(@PathVariable Long id) {
        return service.obtenerPorId(id); // Busca el producto y lo devuelve.
    }

    /**
     * @PostMapping("/productos") mapea peticiones HTTP de tipo POST.
     * El método POST se usa para CREAR un recurso nuevo.
     * 
     * @RequestBody Producto p: Le dice a Spring que coja los datos enviados en el
     *              cuerpo de la petición
     *              (el JSON que envía el frontend con los datos del nuevo producto)
     *              y los meta en un objeto Producto 'p' en Java.
     */

    @PostMapping("/productos")
    public Producto guardar(@RequestBody Producto p) {
        return service.guardar(p); // Llama al servicio para guardar ese nuevo producto en la base de datos.
    }

    /**
     * @PutMapping("/productos/{id}") mapea peticiones de tipo PUT.
     * El método PUT se utiliza para MODIFICAR / EDITAR un recurso que ya existe.
     * Necesita el ID en la ruta (para saber cuál editar) y los datos nuevos en
     * el @RequestBody.
     */

    @PutMapping("/productos/{id}") // <--- NUEVO: Para editar
    public Producto actualizar(@PathVariable Long id, @RequestBody Producto p) {
        p.setId(id); // Forzamos a que el producto 'p' tenga el ID que viene en la ruta, para que
                     // machaque al que ya existe y no cree uno nuevo.
        return service.guardar(p); // El método guardar de JPA (Hibernate) hace un "insert" si no existe el ID, o
                                   // un "update" si el ID ya existe.
    }

    /**
     * @DeleteMapping("/productos/{id}") mapea las peticiones DELETE.
     * Se usa exclusivamente para BORRAR recursos.
     * Solo necesitamos saber la ID del producto a eliminar en la URL.
     */

    @DeleteMapping("/productos/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id); // Pide al servicio que borre el producto correspondiente.
    }
}