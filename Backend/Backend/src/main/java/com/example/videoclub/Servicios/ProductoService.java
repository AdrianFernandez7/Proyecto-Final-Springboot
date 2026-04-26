package com.example.videoclub.Servicios;

import com.example.videoclub.Modelos.Producto;
import com.example.videoclub.Repositorios.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * La anotación @Service indica que esta clase contiene la "Lógica de Negocio".
 * Es la capa intermedia que conecta el Controlador con el Repositorio. 
 */
@Service
public class ProductoService {

    /**
     * @Autowired: Spring inyecta automáticamente una instancia del Repositorio.
     * Así podemos usar sus métodos para interactuar con la base de datos.
     */
    @Autowired
    private ProductoRepository repository;

    /**
     * Obtiene todos los productos almacenados en la base de datos.
     * @return Una lista de objetos Producto.
     */
    public List<Producto> listarTodos() {
        return repository.findAll(); // findAll() es un método que ya viene en JpaRepository.
    }

    /**
     * Busca un único producto por su identificador (ID).
     * @param id El ID del producto.
     * @return El objeto Producto encontrado o NULL si no existe.
     */
    public Producto obtenerPorId(Long id) {
        // .orElse(null) evita errores si no se encuentra nada con ese ID.
        return repository.findById(id).orElse(null);
    }

    /**
     * Guarda un producto en la base de datos.
     * Funciona tanto para insertar uno NUEVO como para ACTUALIZAR uno existente.
     * @param p El objeto producto a guardar.
     * @return El producto guardado (con su ID generado si era nuevo).
     */
    public Producto guardar(Producto p) {
        return repository.save(p); // save() hace un INSERT si el ID es nulo, o un UPDATE si el ID ya existe.
    }

    /**
     * Busca productos filtrándolos por su tipo o categoría.
     * @param tipo Texto a buscar (ej: "Consola").
     * @return Lista de productos que coinciden.
     */
    public List<Producto> buscarPorTipo(String tipo) {
        return repository.findByTipoContainingIgnoreCase(tipo); // Llama a nuestro método personalizado del repositorio.
    }

    /**
     * Elimina un producto de la base de datos permanentemente.
     * @param id El ID del producto que queremos borrar.
     */
    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    /**
     * Método adicional de actualización.
     * En Spring JPA, save() es suficiente para actualizar si el objeto ya trae un ID.
     * @param productoActualizado Objeto con los datos nuevos.
     */
    public void actualizar(Producto productoActualizado) {
        repository.save(productoActualizado);
    }
}