package com.inventa.servicio;

import com.inventa.modelo.Producto;
import com.inventa.repositorio.ProductoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

/**
 * Clase ProductoServicio
 * Capa de servicio para la gestión de productos.
 *
 * @author Inventa Team
 * @version 1.0
 */
@Service
public class ProductoServicio {

    @Autowired
    private ProductoRepositorio productoRepositorio;

    /** Retorna todos los productos */
    public List<Producto> obtenerTodos() {
        return productoRepositorio.findAll();
    }

    /** Busca un producto por ID */
    public Optional<Producto> obtenerPorId(int id) {
        return productoRepositorio.findById(id);
    }

    /** Guarda o actualiza un producto */
    public void guardar(Producto producto) {
        productoRepositorio.save(producto);
    }

    /** Elimina un producto por ID */
    public void eliminar(int id) {
        productoRepositorio.deleteById(id);
    }

    /** Descuenta stock de un producto */
    public boolean descontarStock(int idProducto, int cantidad) {
        Optional<Producto> opt = productoRepositorio.findById(idProducto);
        if (opt.isPresent() && opt.get().getStock() >= cantidad) {
            Producto p = opt.get();
            p.setStock(p.getStock() - cantidad);
            productoRepositorio.save(p);
            return true;
        }
        return false;
    }
}
