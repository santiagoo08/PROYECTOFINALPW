package com.mototodo.mototodo.servicio;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.mototodo.mototodo.entity.Rol;
import com.mototodo.mototodo.repositorio.RolRepositorio;

/**
 * Servicio para gestionar roles de usuarios dentro del sistema MotoTodo.
 *
 * <p>Proporciona métodos para listar todos los roles disponibles y para
 * obtener un rol específico por su ID.</p>
 *
 * <p>Se utiliza {@link RolRepositorio} para acceder a la base de datos.</p>
 */
@Service
public class RolServicio {

    @Autowired
    private RolRepositorio rolRepositorio;

    /**
     * Obtiene la lista completa de roles registrados en el sistema.
     *
     * @return lista de objetos {@link Rol}
     */
    public List<Rol> listarRoles() {
        return rolRepositorio.findAll();
    }

    /**
     * Busca un rol según su identificador único.
     *
     * @param id identificador del rol
     * @return objeto {@link Rol} correspondiente al ID proporcionado,
     *         o {@code null} si no se encuentra
     */
    public Rol obtenerRolPorId(Long id) {
        return rolRepositorio.findById(id).orElse(null);
    }
}
