package com.mototodo.mototodo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.mototodo.mototodo.entity.Motos;
import com.mototodo.mototodo.servicio.MotoServicio;

/**
 * Controlador encargado de gestionar la funcionalidad de comparación de motos.
 * Permite al usuario seleccionar una moto principal y luego elegir otra para
 * visualizar ambas en una vista comparativa.
 *
 * Este controlador utiliza vistas Thymeleaf para mostrar la selección y
 * los resultados comparativos, consumiendo información desde la capa de
 * servicios.
 */
@Controller
public class ControladorComparar {

    /** Servicio encargado de realizar consultas y operaciones relacionadas con motos. */
    @Autowired 
    MotoServicio motoServicio;

    /**
     * Muestra la primera moto seleccionada y una lista de todas las demás motos
     * disponibles en el sistema, para que el usuario elija con cuál realizar la comparación.
     *
     * @param idMoto1 ID de la moto seleccionada inicialmente
     * @param model   objeto utilizado para enviar datos a la vista
     * @return vista "comparacion" donde el usuario escoge la segunda moto
     */
    @GetMapping("/comparar/{idMoto1}")
    public String comparar(
            @PathVariable long idMoto1,
            Model model) {

        // Obtener la primera moto seleccionada
        Motos moto1 = motoServicio.obtenerMotosid(idMoto1);

        // Obtener todas las motos, excluyendo la moto ya seleccionada
        List<Motos> todas = motoServicio.listarMotos();
        todas.removeIf(m -> m.getId() == idMoto1);

        model.addAttribute("moto1", moto1);
        model.addAttribute("motosDisponibles", todas);

        return "comparacion";
    }

    /**
     * Muestra los resultados comparativos entre dos motos seleccionadas por el usuario.
     * Envía ambas entidades a la vista para su análisis visual.
     *
     * @param id1   ID de la primera moto seleccionada
     * @param id2   ID de la segunda moto seleccionada
     * @param model objeto utilizado para enviar datos a la vista
     * @return vista "comparar-resultados" con información comparativa entre ambas motos
     */
    @GetMapping("/resultados/{id1}/{id2}")
    public String compararMotos(@PathVariable Long id1,
                                @PathVariable Long id2,
                                Model model) {

        Motos moto1 = motoServicio.obtenerMotosid(id1);
        Motos moto2 = motoServicio.obtenerMotosid(id2);

        model.addAttribute("moto1", moto1);
        model.addAttribute("moto2", moto2);

        return "comparar-resultados";
    }
}

