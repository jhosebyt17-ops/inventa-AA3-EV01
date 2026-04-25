package com.inventa.controlador;

import com.inventa.modelo.Cliente;
import com.inventa.servicio.ClienteServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Clase ClienteControlador
 * Controlador Spring MVC para la gestión de clientes.
 * Maneja las peticiones HTTP y retorna vistas Thymeleaf.
 *
 * @author Inventa Team
 * @version 1.0
 */
@Controller
@RequestMapping("/clientes")
public class ClienteControlador {

    @Autowired
    private ClienteServicio clienteServicio;

    /** Lista todos los clientes */
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("clientes", clienteServicio.obtenerTodos());
        return "clientes/lista";
    }

    /** Muestra formulario para nuevo cliente */
    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("cliente", new Cliente());
        return "clientes/formulario";
    }

    /** Muestra formulario para editar cliente */
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable int id, Model model) {
        clienteServicio.obtenerPorId(id).ifPresent(c -> model.addAttribute("cliente", c));
        return "clientes/formulario";
    }

    /** Guarda o actualiza un cliente */
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Cliente cliente, RedirectAttributes attr) {
        clienteServicio.guardar(cliente);
        attr.addFlashAttribute("mensaje", "Cliente guardado exitosamente");
        attr.addFlashAttribute("tipo", "success");
        return "redirect:/clientes";
    }

    /** Elimina un cliente */
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id, RedirectAttributes attr) {
        clienteServicio.eliminar(id);
        attr.addFlashAttribute("mensaje", "Cliente eliminado exitosamente");
        attr.addFlashAttribute("tipo", "success");
        return "redirect:/clientes";
    }
}
