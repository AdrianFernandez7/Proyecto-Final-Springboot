package com.example.videoclub.Repositorios;

import com.example.videoclub.Modelos.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

/**
 * El Repositorio es la interfaz que se encarga de hablar directamente con la base de datos.
 * Extendemos de JpaRepository<Producto, Long>:
 * - 'Producto' es la clase (entidad) que gestiona.
 * - 'Long' es el tipo de dato de su ID (@Id).
 * Gracias a esto, ya tenemos métodos como save(), findAll(), deleteById(), etc., sin escribir código.
 */
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    
    /**
     * Método personalizado de búsqueda.
     * Spring Data JPA genera la consulta SQL automáticamente basándose en el nombre del método:
     * - "findByTipo": Indica que queremos buscar por el campo 'tipo'.
     * - "Containing": Indica que queremos usar un operador 'LIKE' en SQL (busca coincidencias parciales).
     * - "IgnoreCase": Indica que debe ignorar mayúsculas y minúsculas al comparar.
     * 
     * @param tipo El texto de la categoría o tipo a buscar.
     * @return Una lista con todos los productos que contengan ese tipo.
     */
    List<Producto> findByTipoContainingIgnoreCase(String tipo);
}