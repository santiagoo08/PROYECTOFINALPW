package com.mototodo.mototodo.servicio;

import java.util.List;
import org.springframework.web.multipart.MultipartFile;
import com.mototodo.mototodo.entity.Motos;

/**
 * Interfaz que define las operaciones de gestión de motos dentro del sistema MotoTodo.
 *
 * <p>Proporciona métodos para realizar operaciones CRUD (Crear, Leer, Actualizar, Eliminar)
 * sobre las motos, incluyendo la gestión de imágenes asociadas a cada moto.</p>
 */
public interface MotoServicio {

    /**
     * Obtiene la lista completa de motos registradas en el sistema.
     *
     * @return lista de objetos {@link Motos}
     */
    List<Motos> listarMotos();

    /**
     * Busca y devuelve una moto según su ID.
     *
     * @param id identificador único de la moto
     * @return objeto {@link Motos} correspondiente al ID proporcionado
     */
    Motos obtenerMotosid(Long id);

    /**
     * Guarda o actualiza una moto en la base de datos.
     * También maneja la carga y almacenamiento de la imagen asociada.
     *
     * @param moto   objeto {@link Motos} con los datos de la moto a guardar
     * @param imagen archivo de imagen que se asociará a la moto
     * @return la moto guardada o actualizada
     */
    Motos guardar(Motos moto, MultipartFile imagen);

    /**
     * Elimina una moto según su ID. 
     * Esta operación también elimina la imagen asociada en el servidor.
     *
     * @param id identificador de la moto a eliminar
     */
    void eliminar(Long id);
}
