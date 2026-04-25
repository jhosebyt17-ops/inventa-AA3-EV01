package com.inventa.repositorio;

import com.inventa.modelo.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Interfaz ProductoRepositorio
 * Repositorio Spring Data JPA para la entidad Producto.
 *
 * @author Inventa Team
 * @version 1.0
 */
@Repository
public interface ProductoRepositorio extends JpaRepository<Producto, Integer> {
}
