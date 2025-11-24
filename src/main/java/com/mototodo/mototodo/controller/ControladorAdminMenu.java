package com.mototodo.mototodo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Controlador encargado de gestionar el acceso al menú principal del
 * administrador dentro del sistema MotoTodo.
 * 
 * Este controlador únicamente muestra la vista inicial del panel de
 * administración, desde donde el usuario con rol administrador puede acceder
 * al resto de funcionalidades del sistema.
 */
@Controller
@RequestMapping("/admin/menu")
public class ControladorAdminMenu {

    /**
     * Carga y muestra la vista correspondiente al menú principal del administrador.
     *
     * @param model modelo utilizado para enviar información a la vista (aunque en
     *              este caso la vista no requiere datos dinámicos)
     * @return nombre de la plantilla HTML que representa el menú del administrador
     */
    @GetMapping
    public String mostraradminmenu(Model model) {
        return "admin/admin-menu";
    }
}

