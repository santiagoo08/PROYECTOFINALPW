package com.mototodo.mototodo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.mototodo.mototodo.entity.Motos;
import com.mototodo.mototodo.servicio.MotoServicio;

/**
 * Controlador encargado de gestionar la visualización pública de las motos.
 * Permite consultar el catálogo completo disponible y visualizar el detalle
 * individual de una moto. Este controlador interactúa con el servicio
 * {@link MotoServicio}, el cual maneja las operaciones relacionadas con la
 * capa de persistencia.
 */
@Controller
@RequestMapping("/motos")
public class ControladorMotos {

    /** Servicio encargado de realizar operaciones relacionadas con las motos. */
    @Autowired 
    MotoServicio motoServicio;

    /**
     * Muestra el catálogo completo de motos registradas en el sistema.
     * Los datos obtenidos se envían a la vista para ser mostrados al usuario.
     *
     * @param model objeto que permite enviar información a la vista
     * @return vista correspondiente al catálogo de motos
     */
    @GetMapping("/catalogo")
    public String verCatalogo(Model model) {
        model.addAttribute("motos", motoServicio.listarMotos());
        return "catalogo";
    }

    /**
     * Muestra los detalles de una moto específica según su identificador.
     * Además, envía la lista completa de motos, útil para vistas que ofrecen
     * sugerencias o elementos relacionados.
     *
     * @param id identificador único de la moto
     * @param model objeto que permite enviar información a la vista
     * @return vista con los detalles de la moto seleccionada
     */
    @GetMapping("/{id}")
    public String verDetalle(@PathVariable long id, Model model) {
        Motos motos = motoServicio.obtenerMotosid(id);
        model.addAttribute("moto", motos);
        model.addAttribute("motos", motoServicio.listarMotos());
        return "informacion4v";
    }
}


