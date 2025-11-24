package com.mototodo.mototodo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.mototodo.mototodo.entity.Usuarios;
import com.mototodo.mototodo.servicio.RolServicio;
import com.mototodo.mototodo.servicio.UsuarioServicio;
import com.mototodo.mototodo.usuariosDTO.UsuarioDTO;

/**
 * Controlador encargado de gestionar las operaciones relacionadas con los usuarios
 * dentro del panel de administración. Maneja las acciones de listar, crear,
 * editar, actualizar y eliminar usuarios mediante vistas Thymeleaf.
 *
 * <p>Este controlador utiliza {@link UsuarioServicio} para la lógica de negocio
 * relacionada con usuarios y {@link RolServicio} para la gestión de roles.</p>
 */
@Controller
@RequestMapping("/admin/usuarios")
public class UsuarioControlador {

    @Autowired
    private UsuarioServicio usuarioServicio;

    @Autowired
    RolServicio rolServicio;

    /**
     * Muestra la lista completa de usuarios registrados en el sistema.
     *
     * @param model objeto que permite enviar datos a la vista
     * @return plantilla Thymeleaf "admin/usuarios"
     */
    @GetMapping
    public String listaUsuarios(Model model) {
        model.addAttribute("usuarios", usuarioServicio.listarUsuarios());
        return "admin/usuarios";
    }

    /**
     * Muestra el formulario para crear un nuevo usuario.
     *
     * <p>Si el formulario fue enviado previamente con errores,
     * se cargan los datos almacenados en flash attributes.</p>
     *
     * @param model modelo para enviar datos a la vista
     * @return plantilla "admin/usuario-form"
     */
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevoUsuario(Model model) {
        if (!model.containsAttribute("usuarioDTO")) {
            model.addAttribute("usuarioDTO", new UsuarioDTO());
        }
        model.addAttribute("id", null);
        model.addAttribute("roles", rolServicio.listarRoles());
        return "admin/usuario-form";
    }

    /**
     * Guarda un nuevo usuario registrado desde el formulario.
     *
     * @param usuarioDTO objeto con los datos ingresados por el usuario
     * @param redirect permite enviar mensajes entre redirecciones
     * @return redirección al listado o nuevamente al formulario en caso de error
     */
    @PostMapping("/guardar")
    public String guardarUsuario(@ModelAttribute UsuarioDTO usuarioDTO,
                                 RedirectAttributes redirect) {
        try {
            usuarioServicio.guardar(usuarioDTO);
            return "redirect:/admin/usuarios?created";
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("error", "El nombre de usuario ya está registrado, intente de nuevo");
            redirect.addFlashAttribute("usuarioDTO", usuarioDTO);
            return "redirect:/admin/usuarios/nuevo";
        }
    }

    /**
     * Muestra el formulario para editar un usuario existente.
     *
     * @param id identificador del usuario a editar
     * @param model modelo para enviar información a la vista
     * @return plantilla "admin/usuario-form"
     */
    @GetMapping("/editar/{id}")
    public String editarUsuario(@PathVariable Long id, Model model) {
        Usuarios usuario = usuarioServicio.obtenerUsuariosid(id);

        UsuarioDTO dto = new UsuarioDTO();
        dto.setUserName(usuario.getUserName());
        dto.setRolId(usuario.getRoles().iterator().next().getId());

        model.addAttribute("usuarioDTO", dto);
        model.addAttribute("id", id);
        model.addAttribute("roles", rolServicio.listarRoles());

        return "admin/usuario-form";
    }

    /**
     * Actualiza los datos de un usuario existente.
     *
     * @param id identificador del usuario a actualizar
     * @param usuarioDTO datos modificados enviados desde el formulario
     * @param redirect permite enviar mensajes en la redirección
     * @return redirección al listado o nuevamente al formulario en caso de error
     */
    @PostMapping("/actualizar/{id}")
    public String actualizarUsuario(@PathVariable Long id,
                                    @ModelAttribute UsuarioDTO usuarioDTO,
                                    RedirectAttributes redirect) {

        try {
            usuarioServicio.actualizaruser(id, usuarioDTO);
            return "redirect:/admin/usuarios?updated";

        } catch (RuntimeException e) {
            redirect.addFlashAttribute("error", e.getMessage());
            redirect.addFlashAttribute("usuarioDTO", usuarioDTO);

            return "redirect:/admin/usuarios/editar/" + id;
        }
    }

    /**
     * Elimina un usuario según su identificador.
     *
     * @param id identificador del usuario a eliminar
     * @return redirección al listado con mensaje de eliminación
     */
    @GetMapping("/eliminar/{id}")
    public String eliminarUsuario(@PathVariable Long id) {
        usuarioServicio.eliminar(id);
        return "redirect:/admin/usuarios?deleted";
    }
}
