package com.mototodo.mototodo.servicio;

import java.util.List;
import com.mototodo.mototodo.entity.Usuarios;
import com.mototodo.mototodo.usuariosDTO.UsuarioDTO;

/**
 * Interfaz de servicio que define las operaciones para la gestión de usuarios
 * dentro del sistema MotoTodo.
 *
 * <p>Incluye métodos para registrar, actualizar, listar y eliminar usuarios,
 * así como para obtener un usuario específico por su ID.</p>
 */
public interface UsuarioServicio  {

    /**
     * Guarda un nuevo usuario en la base de datos a partir de un {@link UsuarioDTO}.
     * Se encarga de mapear los datos del formulario a la entidad Usuario
     * y de asignar roles según las reglas del sistema.
     *
     * @param registroDto datos del usuario provenientes del formulario de registro
     * @return usuario creado y guardado en la base de datos
     */
    Usuarios guardar(UsuarioDTO registroDto);
    
    /**
     * Elimina un usuario existente según su ID.
     *
     * @param id identificador del usuario a eliminar
     */
    void eliminar(Long id);
    
    /**
     * Actualiza la información de un usuario existente.
     *
     * @param id identificador del usuario a actualizar
     * @param usuarioDTO datos actualizados del usuario
     * @return usuario actualizado con la información modificada
     */
    Usuarios actualizaruser(long id, UsuarioDTO usuarioDTO);
    
    /**
     * Devuelve una lista de todos los usuarios registrados en el sistema.
     *
     * @return lista de usuarios
     */
    List<Usuarios> listarUsuarios();

    /**
     * Obtiene un usuario por su ID.
     *
     * @param id identificador del usuario
     * @return usuario correspondiente al ID proporcionado, o null si no existe
     */
    Usuarios obtenerUsuariosid(Long id);
}

