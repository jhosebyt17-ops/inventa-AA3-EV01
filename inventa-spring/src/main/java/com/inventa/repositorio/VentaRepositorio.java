package com.inventa.repositorio;

import com.inventa.modelo.Venta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Interfaz VentaRepositorio
 * Repositorio Spring Data JPA para la entidad Venta.
 *
 * @author Inventa Team
 * @version 1.0
 */
@Repository
public interface VentaRepositorio extends JpaRepository<Venta, Integer> {
}
