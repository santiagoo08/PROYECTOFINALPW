package com.mototodo.mototodo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.mototodo.mototodo.entity.Motos;
import com.mototodo.mototodo.servicio.MotoServicio;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Controlador encargado de gestionar las operaciones administrativas relacionadas
 * con la gestión de motos dentro del sistema. Permite listar, registrar, editar
 * y eliminar motos, así como manejar sus imágenes.
 * 
 * Este controlador interactúa con la capa de servicio {@link MotoServicio} para
 * realizar las operaciones correspondientes.
 */
@Controller
@RequestMapping("/admin/motos")
public class ControladorAdmin {

    @Autowired
    MotoServicio motoServicio;

    /**
     * Muestra la lista completa de motos registradas en el sistema.
     *
     * @param model modelo que transporta los datos hacia la vista
     * @return vista con el listado de motos
     */
    @GetMapping
    public String listarMotos(Model model) {
        model.addAttribute("motos", motoServicio.listarMotos());
        return "admin/lista";
    }

    /**
     * Muestra el formulario para registrar una nueva moto.  
     * Si el modelo no contiene previamente una moto (por ejemplo, tras un error),
     * se crea una instancia vacía.
     *
     * @param model modelo utilizado para enviar la información a la vista
     * @return vista del formulario de registro de moto
     */
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevaMoto(Model model) {
        if (!model.containsAttribute("moto")) {
            model.addAttribute("moto", new Motos());
        }
        return "admin/moto-form";
    }

    /**
     * Guarda una nueva moto o actualiza una existente junto con su imagen.
     *
     * @param moto     objeto {@link Motos} con los datos del formulario
     * @param imagen   archivo de imagen enviado por el usuario
     * @param redirect atributos para enviar mensajes temporales tras redirecciones
     * @return redirección a la lista de motos o al formulario en caso de error
     */
    @PostMapping("/guardar")
    public String guardarMoto(
            @ModelAttribute Motos moto,
            @RequestParam("imagen") MultipartFile imagen,
            RedirectAttributes redirect) {

        try {
            motoServicio.guardar(moto, imagen);
            return "redirect:/admin/motos?guardado";

        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("error", e.getMessage());
            redirect.addFlashAttribute("moto", moto);

            if (moto.getId() != null) {
                return "redirect:/admin/motos/editar/" + moto.getId();
            }

            return "redirect:/admin/motos/nuevo";
        }
    }

    /**
     * Carga la información de una moto existente para poder editarla.
     *
     * @param id    identificador de la moto a editar
     * @param model modelo para enviar la moto hacia la vista
     * @return formulario prellenado con los datos de la moto
     */
    @GetMapping("/editar/{id}")
    public String editarMoto(@PathVariable Long id, Model model) {
        model.addAttribute("moto", motoServicio.obtenerMotosid(id));
        return "admin/moto-form";
    }

    /**
     * Elimina una moto del sistema junto con su imagen asociada.
     *
     * @param id identificador de la moto a eliminar
     * @return redirección hacia el listado de motos
     */
    @GetMapping("/eliminar/{id}")
    public String eliminarMoto(@PathVariable Long id) {
        motoServicio.eliminar(id);
        return "redirect:/admin/motos?eliminado";
    }
}
