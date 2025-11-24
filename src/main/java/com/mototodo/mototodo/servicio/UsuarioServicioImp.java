package com.mototodo.mototodo.servicio;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.mototodo.mototodo.entity.Rol;
import com.mototodo.mototodo.entity.Usuarios;
import com.mototodo.mototodo.repositorio.RolRepositorio;
import com.mototodo.mototodo.repositorio.UsuarioRepositorio;
import com.mototodo.mototodo.usuariosDTO.UsuarioDTO;

/**
 * Implementación del servicio de usuarios dentro del sistema MotoTodo.
 * <p>
 * Gestiona el registro, actualización, eliminación y consulta de usuarios.
 * Además, maneja la asignación automática de roles y la codificación de
 * contraseñas utilizando Spring Security.
 * </p>
 */
@Service
public class UsuarioServicioImp implements UsuarioServicio {

    @Autowired
    private UsuarioRepositorio usuarioRepositorio;
    
    @Autowired
    private RolRepositorio rolRepositorio;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    /**
     * Registra un nuevo usuario.
     * <p>
     * El primer usuario registrado en el sistema recibe automáticamente el
     * rol ADMIN. Los usuarios siguientes reciben el rol USUARIO.
     * </p>
     *
     * @param registroDto DTO con los datos del usuario desde el formulario de registro.
     * @return Usuario creado y persistido en la base de datos.
     * @throws IllegalArgumentException si el nombre de usuario ya existe.
     * @throws RuntimeException si el rol asignado no se encuentra en la base de datos.
     */
    @Override
    public Usuarios guardar(UsuarioDTO registroDto) {
        long cantUsers = usuarioRepositorio.count();

        Usuarios existente = usuarioRepositorio.findByUserName(registroDto.getUserName());
        if (existente != null) {
            throw new IllegalArgumentException("El nombre de usuario ya está en uso");
        }

        Rol rol;
        if (cantUsers == 0) {
            rol = rolRepositorio.findByRolName("ROLE_ADMIN")
                    .orElseThrow(() -> new RuntimeException("Error: Rol ADMIN no encontrado"));
        } else {
            rol = rolRepositorio.findByRolName("ROLE_USUARIO")
                    .orElseThrow(() -> new RuntimeException("Error: Rol USUARIO no encontrado"));
        }

        Set<Rol> roles = new HashSet<>();
        roles.add(rol);

        Usuarios usuario = new Usuarios();
        usuario.setUserName(registroDto.getUserName());
        usuario.setPassword(passwordEncoder.encode(registroDto.getPassword()));
        usuario.setRoles(roles);

        return usuarioRepositorio.save(usuario);
    }

    /**
     * Elimina un usuario existente según su ID.
     *
     * @param id ID del usuario a eliminar.
     * @throws RuntimeException si el usuario no existe.
     */
    @Override
    public void eliminar(Long id) {
        Usuarios usuario = obtenerUsuariosid(id);
        usuarioRepositorio.delete(usuario);
    }

    /**
     * Lista todos los usuarios registrados, excluyendo al usuario
     * actualmente autenticado en sesión.
     *
     * @return Lista de usuarios.
     */
    @Override
    public List<Usuarios> listarUsuarios() {
        String usuarioActual = SecurityContextHolder.getContext().getAuthentication().getName();
        
        return usuarioRepositorio.findAll()
                .stream()
                .filter(u -> !u.getUserName().equals(usuarioActual))
                .toList();
    }

    /**
     * Actualiza la información de un usuario existente.
     * <p>
     * Permite modificar el username, contraseña y rol del usuario.
     * Valida que el nuevo username no esté siendo usado por otro usuario.
     * </p>
     *
     * @param id ID del usuario a actualizar.
     * @param usuarioDTO DTO con los nuevos datos del usuario.
     * @return Usuario actualizado.
     * @throws IllegalArgumentException si el nuevo username ya está en uso por otro usuario.
     * @throws RuntimeException si el rol indicado no existe en la base de datos.
     */
    @Override
    public Usuarios actualizaruser(long id, UsuarioDTO usuarioDTO) {
        Usuarios usuarios = obtenerUsuariosid(id);

        if (!usuarios.getUserName().equals(usuarioDTO.getUserName())) {
            Usuarios existente = usuarioRepositorio.findByUserName(usuarioDTO.getUserName());
            if (existente != null && existente.getUserId() != id) {
                throw new IllegalArgumentException("El nombre de usuario ya está en uso por otro usuario");
            }
        }
        usuarios.setUserName(usuarioDTO.getUserName());

        if (usuarioDTO.getRolId() != null) {
            Rol rol = rolRepositorio.findById(usuarioDTO.getRolId())
                    .orElseThrow(() -> new RuntimeException("Rol no encontrado"));

            Set<Rol> roles = new HashSet<>();
            roles.add(rol);
            usuarios.setRoles(roles);
        }

        if (usuarioDTO.getPassword() != null && !usuarioDTO.getPassword().isBlank()) {
            usuarios.setPassword(passwordEncoder.encode(usuarioDTO.getPassword()));
        }

        return usuarioRepositorio.save(usuarios);
    }

    /**
     * Obtiene un usuario por su ID.
     *
     * @param id ID del usuario.
     * @return Usuario encontrado.
     * @throws RuntimeException si el usuario no existe.
     */
    @Override
    public Usuarios obtenerUsuariosid(Long id) {
        return usuarioRepositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: " + id));
    }
}
