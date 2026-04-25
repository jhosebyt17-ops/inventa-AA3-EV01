package com.inventa.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Clase InicioControlador
 * Controlador para la página principal del sistema.
 *
 * @author Inventa Team
 * @version 1.0
 */
@Controller
public class InicioControlador {

    /** Redirige la raíz a la página de inicio */
    @GetMapping("/")
    public String inicio() {
        return "index";
    }
}
