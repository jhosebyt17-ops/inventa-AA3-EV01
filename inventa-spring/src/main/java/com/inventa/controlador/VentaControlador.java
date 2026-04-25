package com.inventa.controlador;

import com.inventa.modelo.*;
import com.inventa.servicio.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.List;

/**
 * Clase VentaControlador
 * Controlador Spring MVC para la gestión de ventas.
 *
 * @author Inventa Team
 * @version 1.0
 */
@Controller
@RequestMapping("/ventas")
public class VentaControlador {

    @Autowired private VentaServicio    ventaServicio;
    @Autowired private ClienteServicio  clienteServicio;
    @Autowired private ProductoServicio productoServicio;

    /** Lista todas las ventas */
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("ventas", ventaServicio.obtenerTodas());
        return "ventas/lista";
    }

    /** Muestra formulario para nueva venta */
    @GetMapping("/nueva")
    public String nueva(Model model) {
        model.addAttribute("clientes",  clienteServicio.obtenerTodos());
        model.addAttribute("productos", productoServicio.obtenerTodos());
        return "ventas/formulario";
    }

    /** Muestra detalle de una venta */
    @GetMapping("/detalle/{id}")
    public String detalle(@PathVariable int id, Model model) {
        ventaServicio.obtenerPorId(id).ifPresent(v -> model.addAttribute("venta", v));
        return "ventas/detalle";
    }

    /** Registra una nueva venta */
    @PostMapping("/guardar")
    public String guardar(@RequestParam int idCliente,
                          @RequestParam List<Integer> idsProducto,
                          @RequestParam List<Integer> cantidades,
                          RedirectAttributes attr) {
        Venta venta = new Venta();
        clienteServicio.obtenerPorId(idCliente).ifPresent(venta::setCliente);

        double total = 0;
        for (int i = 0; i < idsProducto.size(); i++) {
            int idProducto = idsProducto.get(i);
            int cantidad   = cantidades.get(i);
            var optProd = productoServicio.obtenerPorId(idProducto);
            if (optProd.isPresent() && cantidad > 0) {
                Producto p = optProd.get();
                DetalleVenta d = new DetalleVenta();
                d.setVenta(venta);
                d.setProducto(p);
                d.setCantidad(cantidad);
                d.setPrecioUnitario(p.getPrecio());
                d.setSubtotal(cantidad * p.getPrecio());
                venta.getDetalles().add(d);
                total += d.getSubtotal();
                productoServicio.descontarStock(idProducto, cantidad);
            }
        }
        venta.setTotal(total);
        ventaServicio.guardar(venta);
        attr.addFlashAttribute("mensaje", "Venta registrada exitosamente");
        attr.addFlashAttribute("tipo", "success");
        return "redirect:/ventas";
    }

    /** Anula una venta */
    @GetMapping("/anular/{id}")
    public String anular(@PathVariable int id, RedirectAttributes attr) {
        ventaServicio.anular(id);
        attr.addFlashAttribute("mensaje", "Venta anulada exitosamente");
        attr.addFlashAttribute("tipo", "success");
        return "redirect:/ventas";
    }

    /** Elimina una venta */
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id, RedirectAttributes attr) {
        ventaServicio.eliminar(id);
        attr.addFlashAttribute("mensaje", "Venta eliminada exitosamente");
        attr.addFlashAttribute("tipo", "success");
        return "redirect:/ventas";
    }
}
