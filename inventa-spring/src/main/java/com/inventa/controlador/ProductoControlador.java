package com.inventa.controlador;

import com.inventa.modelo.Producto;
import com.inventa.servicio.ProductoServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Clase ProductoControlador
 * Controlador Spring MVC para la gestión de productos.
 *
 * @author Inventa Team
 * @version 1.0
 */
@Controller
@RequestMapping("/productos")
public class ProductoControlador {

    @Autowired
    private ProductoServicio productoServicio;

    /** Lista todos los productos */
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("productos", productoServicio.obtenerTodos());
        return "productos/lista";
    }

    /** Muestra formulario para nuevo producto */
    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("producto", new Producto());
        return "productos/formulario";
    }

    /** Muestra formulario para editar producto */
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable int id, Model model) {
        productoServicio.obtenerPorId(id).ifPresent(p -> model.addAttribute("producto", p));
        return "productos/formulario";
    }

    /** Guarda o actualiza un producto */
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Producto producto, RedirectAttributes attr) {
        productoServicio.guardar(producto);
        attr.addFlashAttribute("mensaje", "Producto guardado exitosamente");
        attr.addFlashAttribute("tipo", "success");
        return "redirect:/productos";
    }

    /** Elimina un producto */
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id, RedirectAttributes attr) {
        productoServicio.eliminar(id);
        attr.addFlashAttribute("mensaje", "Producto eliminado exitosamente");
        attr.addFlashAttribute("tipo", "success");
        return "redirect:/productos";
    }
}
