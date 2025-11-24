package com.mototodo.mototodo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Controlador encargado de gestionar la página principal del sitio y
 * manejar la ruta raíz del proyecto. Este controlador sirve como punto
 * de entrada para los usuarios cuando visitan la aplicación.
 *
 * <p>Cuando un usuario accede a la raíz ("/"), el sistema carga la vista
 * correspondiente a la página de inicio.</p>
 */
@Controller
@RequestMapping("/")
public class ControladorIncioError {
    
    /**
     * Muestra la página de inicio del sitio web.
     * 
     * <p>Este método se ejecuta cuando el usuario ingresa directamente
     * a la ruta raíz del proyecto. Retorna el nombre de la vista que 
     * debe renderizarse, en este caso "inicio".</p>
     *
     * @return la vista principal del sitio
     */
    @GetMapping
    public String mostrarinicio() {
        return "inicio"; // Carga la vista principal del sitio
    }
}
