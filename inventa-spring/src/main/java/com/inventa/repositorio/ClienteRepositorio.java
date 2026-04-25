package com.inventa.repositorio;

import com.inventa.modelo.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Interfaz ClienteRepositorio
 * Repositorio Spring Data JPA para la entidad Cliente.
 * Hereda operaciones CRUD automáticamente de JpaRepository.
 *
 * @author Inventa Team
 * @version 1.0
 */
@Repository
public interface ClienteRepositorio extends JpaRepository<Cliente, Integer> {
}
