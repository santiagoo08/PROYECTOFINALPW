package com.mototodo.mototodo.restcontroller;

import com.mototodo.mototodo.entity.Motos;
import com.mototodo.mototodo.servicio.MotoServicio;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST encargado de exponer la API relacionada con la
 * gestión de motos. Permite realizar operaciones CRUD mediante JSON
 * y facilita su documentación automática mediante Swagger/OpenAPI.
 */
@RestController
@RequestMapping("/api/motos")
@Tag(name = "Motos", description = "API para la gestión y administración de motos")
public class MotoRestController {

    @Autowired
    private MotoServicio motoServicio;

    /**
     * Lista todas las motos existentes en la base de datos.
     *
     * @return lista completa de objetos Motos
     */
    @GetMapping
    @Operation(
        summary = "Listar todas las motos",
        description = "Devuelve una lista con todas las motos registradas en el sistema."
    )
    public List<Motos> listar() {
        return motoServicio.listarMotos();
    }

    /**
     * Obtiene una moto según su identificador único.
     *
     * @param id identificador de la moto
     * @return objeto Moto correspondiente al ID
     */
    @GetMapping("/{id}")
    @Operation(
        summary = "Obtener una moto por su ID",
        description = "Busca y devuelve una moto específica según el ID proporcionado."
    )
    public Motos obtener(@PathVariable Long id) {
        return motoServicio.obtenerMotosid(id);
    }

    /**
     * Crea una nueva moto basada en los datos enviados en el cuerpo de la solicitud.
     *
     * @param moto objeto Moto recibido en formato JSON
     * @return moto creada y almacenada
     */
    @PostMapping
    @Operation(
        summary = "Crear una nueva moto",
        description = "Recibe un objeto Moto en formato JSON y lo guarda en la base de datos."
    )
    public Motos crear(@RequestBody Motos moto) {
        return motoServicio.guardar(moto, null);
    }

    /**
     * Actualiza una moto existente según su ID.
     *
     * @param id identificador de la moto a actualizar
     * @param moto datos actualizados enviados por el usuario
     * @return moto actualizada
     */
    @PutMapping("/{id}")
    @Operation(
        summary = "Actualizar una moto existente",
        description = "Modifica los datos de una moto previamente registrada utilizando su ID."
    )
    public Motos actualizar(@PathVariable Long id, @RequestBody Motos moto) {
        moto.setId(id);
        return motoServicio.guardar(moto, null);
    }

    /**
     * Elimina una moto según su identificador.
     *
     * @param id ID de la moto a eliminar
     * @return mensaje confirmando la eliminación
     */
    @DeleteMapping("/{id}")
    @Operation(
        summary = "Eliminar una moto",
        description = "Elimina una moto existente del sistema utilizando su ID."
    )
    public String eliminar(@PathVariable Long id) {
        motoServicio.eliminar(id);
        return "Moto eliminada";
    }
}
