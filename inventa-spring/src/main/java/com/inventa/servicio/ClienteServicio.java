package com.inventa.servicio;

import com.inventa.modelo.Cliente;
import com.inventa.repositorio.ClienteRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

/**
 * Clase ClienteServicio
 * Capa de servicio para la gestión de clientes.
 * Contiene la lógica de negocio y usa el repositorio para acceder a la BD.
 *
 * @author Inventa Team
 * @version 1.0
 */
@Service
public class ClienteServicio {

    @Autowired
    private ClienteRepositorio clienteRepositorio;

    /** Retorna todos los clientes */
    public List<Cliente> obtenerTodos() {
        return clienteRepositorio.findAll();
    }

    /** Busca un cliente por ID */
    public Optional<Cliente> obtenerPorId(int id) {
        return clienteRepositorio.findById(id);
    }

    /** Guarda o actualiza un cliente */
    public void guardar(Cliente cliente) {
        clienteRepositorio.save(cliente);
    }

    /** Elimina un cliente por ID */
    public void eliminar(int id) {
        clienteRepositorio.deleteById(id);
    }
}
