package com.mototodo.mototodo.servicio;

import java.util.Collection;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.mototodo.mototodo.entity.Rol;
import com.mototodo.mototodo.entity.Usuarios;
import com.mototodo.mototodo.repositorio.UsuarioRepositorio;

/**
 * Servicio de seguridad que implementa {@link UserDetailsService} para integrar
 * la autenticación de Spring Security con los usuarios almacenados en la base de datos.
 *
 * <p>Se encarga de cargar la información del usuario, sus contraseñas y roles,
 * convirtiendo los roles en autoridades válidas para Spring Security.</p>
 */
@Service
public class SecurityService implements UserDetailsService {

    @Autowired
    private UsuarioRepositorio repository;

    /**
     * Busca un usuario por su nombre de usuario (username) y construye
     * un objeto {@link UserDetails} que Spring Security utilizará
     * para la autenticación.
     *
     * @param username nombre de usuario ingresado
     * @return objeto {@link UserDetails} con datos del usuario y roles
     * @throws UsernameNotFoundException si no se encuentra el usuario
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Usuarios usuario = repository.findByUserName(username);

        if (usuario == null) {
            throw new UsernameNotFoundException("Usuario o contraseña inválida");
        }

        return new User(
                usuario.getUserName(),
                usuario.getPassword(),
                mapearAutoridadesRoles(usuario.getRoles())
        );
    }

    /**
     * Convierte los roles de la entidad {@link Rol} en
     * autoridades de Spring Security ({@link GrantedAuthority}).
     *
     * <p>Es importante que los roles incluyan el prefijo "ROLE_"
     * para cumplir con las convenciones de Spring Security.</p>
     *
     * @param roles colección de roles del usuario
     * @return colección de autoridades listas para Spring Security
     */
    private Collection<? extends GrantedAuthority> mapearAutoridadesRoles(Collection<Rol> roles) {
        return roles.stream()
                .map(role -> new SimpleGrantedAuthority(role.getRolName()))
                .collect(Collectors.toList());
    }
}
