package com.mototodo.mototodo.entity;

import java.util.Collection;
import java.util.HashSet;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidad que representa a un usuario dentro del sistema.
 * Soporta múltiples roles mediante una relación ManyToMany.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "usuarios")
public class Usuarios {

    /** ID autogenerado del usuario */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Long userId;

    /** Nombre de usuario utilizado para autenticación */
    @Column(name = "user_name")
    private String userName;

    /** Contraseña encriptada del usuario */
    @Column(name = "user_password")
    private String password;

    /**
     * Relación ManyToMany: un usuario puede tener varios roles.
     * Cargado de manera EAGER para usar roles en autenticación.
     */
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "users_roles",
        joinColumns = @JoinColumn(name = "user_id"),
        inverseJoinColumns = @JoinColumn(name = "rol_id")
    )
    private Collection<Rol> roles = new HashSet<>();

   
}




