package com.inventa.servicio;

import com.inventa.modelo.Venta;
import com.inventa.repositorio.VentaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

/**
 * Clase VentaServicio
 * Capa de servicio para la gestión de ventas.
 *
 * @author Inventa Team
 * @version 1.0
 */
@Service
public class VentaServicio {

    @Autowired
    private VentaRepositorio ventaRepositorio;

    /** Retorna todas las ventas */
    public List<Venta> obtenerTodas() {
        return ventaRepositorio.findAll();
    }

    /** Busca una venta por ID */
    public Optional<Venta> obtenerPorId(int id) {
        return ventaRepositorio.findById(id);
    }

    /** Guarda una venta */
    public void guardar(Venta venta) {
        ventaRepositorio.save(venta);
    }

    /** Elimina una venta por ID */
    public void eliminar(int id) {
        ventaRepositorio.deleteById(id);
    }

    /** Anula una venta cambiando su estado */
    public void anular(int id) {
        ventaRepositorio.findById(id).ifPresent(v -> {
            v.setEstado("ANULADA");
            ventaRepositorio.save(v);
        });
    }
}
