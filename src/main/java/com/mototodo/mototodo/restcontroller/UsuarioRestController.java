package com.mototodo.mototodo.restcontroller;

import com.mototodo.mototodo.entity.Usuarios;
import com.mototodo.mototodo.servicio.UsuarioServicio;
import com.mototodo.mototodo.usuariosDTO.UsuarioDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@Tag(name = "Usuarios", description = "API para gestión de usuarios")
public class UsuarioRestController {

    @Autowired
    private UsuarioServicio usuarioServicio;

    @GetMapping
    @Operation(
            summary = "Listar todos los usuarios",
            description = "Devuelve una lista con todos los usuarios registrados en la base de datos"
    )
    public List<Usuarios> listar() {
        return usuarioServicio.listarUsuarios();
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Obtener usuario por ID",
            description = "Devuelve un usuario específico según su ID"
    )
    public Usuarios obtener(@PathVariable Long id) {
        return usuarioServicio.obtenerUsuariosid(id);
    }

    @PostMapping
    @Operation(
            summary = "Crear un nuevo usuario",
            description = "Recibe un objeto UsuarioDTO y lo guarda en la base de datos"
    )
    public Usuarios crear(@RequestBody UsuarioDTO dto) {
        return usuarioServicio.guardar(dto);
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Actualizar un usuario existente",
            description = "Actualiza la información del usuario indicado por su ID"
    )
    public Usuarios actualizar(@PathVariable Long id, @RequestBody UsuarioDTO dto) {
        return usuarioServicio.actualizaruser(id, dto);
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Eliminar un usuario",
            description = "Elimina el usuario indicado por ID"
    )
    public String eliminar(@PathVariable Long id) {
        usuarioServicio.eliminar(id);
        return "Usuario eliminado";
    }
}
