package com.mototodo.mototodo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.beans.factory.annotation.Autowired;

import com.mototodo.mototodo.repositorio.UsuarioRepositorio;
import com.mototodo.mototodo.servicio.UsuarioServicio;
import com.mototodo.mototodo.usuariosDTO.UsuarioDTO;

/**
 * Controlador encargado del registro de nuevos usuarios en el sistema.
 * Gestiona la visualización del formulario de registro y el procesamiento
 * de la información enviada por el usuario. Utiliza un DTO para encapsular
 * los datos de registro y servicios que permiten interactuar con la capa
 * de persistencia.
 */
@Controller
public class RegistroUsuarioControlador {

    /** Repositorio utilizado para verificar la existencia de usuarios registrados. */
    @Autowired
    UsuarioRepositorio usuarioRepositorio;

    /** Servicio encargado de manejar las operaciones relacionadas con usuarios. */
    @Autowired
    private UsuarioServicio usuarioServicio;

    /**
     * Muestra el formulario de registro de usuario.
     *  
     * @param model objeto que permite enviar datos a la vista
     * @return vista del formulario de registro
     */
    @GetMapping("/registro")
    public String mostrarFormularioRegistro(Model model) {
        model.addAttribute("usuario", new UsuarioDTO());
        return "registro";
    }

    /**
     * Procesa el formulario de registro y crea un nuevo usuario en el sistema.
     * Antes de registrar, valida que el nombre de usuario no exista previamente.
     *
     * @param registroDTO objeto que recibe los datos del usuario desde el formulario
     * @return redirección indicando éxito o error del proceso
     */
    @PostMapping("/registro")
    public String registrarCuentaDeUsuario(
            @ModelAttribute("usuario") UsuarioDTO registroDTO) {

        // Validar nombre de usuario repetido
        if (usuarioRepositorio.findByUserName(registroDTO.getUserName()) != null) {
            return "redirect:/registro?errorUsuario";
        }

        usuarioServicio.guardar(registroDTO);
        return "redirect:/registro?exito";
    }
}
