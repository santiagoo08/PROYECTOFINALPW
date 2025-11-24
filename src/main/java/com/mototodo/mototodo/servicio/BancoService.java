package com.mototodo.mototodo.servicio;

import java.util.List;
import com.mototodo.mototodo.entity.Bancos;

/**
 * Interfaz que define las operaciones relacionadas con la gestión de bancos
 * dentro del sistema MotoTodo.
 *
 * <p>Proporciona métodos para listar todos los bancos registrados y para
 * obtener un banco específico mediante su identificador.</p>
 */
public interface BancoService {

    /**
     * Obtiene la lista completa de bancos registrados en el sistema.
     *
     * @return lista de objetos {@link Bancos} disponibles
     */
    List<Bancos> listar();

    /**
     * Busca y devuelve un banco según su ID.
     *
     * @param id identificador único del banco a buscar
     * @return objeto {@link Bancos} correspondiente al ID proporcionado
     */
    Bancos obtenerPorId(Long id);
}
