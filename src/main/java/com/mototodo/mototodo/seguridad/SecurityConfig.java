	package com.mototodo.mototodo.seguridad;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandler;

/**
 * Clase principal de configuración de Spring Security.
 * Define permisos, login, logout, manejo de excepciones y el proveedor de autenticación.
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private UserDetailsService userDetailsService;

    /**
     * Configura el comportamiento de seguridad:
     * Rutas públicas
     *Rutas protegidas por rol
     * Login personalizado
     * Logout
     * Manejo de errores
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                //  Permisos a rutas
                .authorizeHttpRequests(request -> {

                    // Rutas públicas
                    request.requestMatchers(
                            "/login", "/registro", "/contacto", "/",
                            "/css/**", "/js/**", 
                            "/motos/catalogo", "/img/**"
                    ).permitAll();

                    // Solo ADMIN puede entrar a /admin/**
                    request.requestMatchers("/admin/**", "/swagger-ui/**","/v3/api-docs/**","/api/**").hasRole("ADMIN");

                    // Cualquier otra URL requiere estar autenticado
                    request.anyRequest().authenticated();
                })

                //  Configuración de login
                .formLogin(form -> form
                        .loginPage("/login")   // Página personalizada de login
                        .successHandler((request, response, authentication) -> {

                            // Redirección por rol
                            authentication.getAuthorities().forEach(auth -> {
                                try {
                                    if (auth.getAuthority().equals("ROLE_ADMIN")) {
                                        response.sendRedirect("/motos/catalogo");
                                    } else if (auth.getAuthority().equals("ROLE_USUARIO")) {
                                        response.sendRedirect("/motos/catalogo");
                                    } else {
                                        response.sendRedirect("/motos/catalogo");
                                    }
                                } catch (Exception e) {
                                    throw new RuntimeException(e);
                                }
                            });
                        })
                        .permitAll()
                )

                //  Configuración de logout
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout")
                        .invalidateHttpSession(true)
                        .clearAuthentication(true)
                        .deleteCookies("JSESSIONID")
                        .permitAll()
                )

                //  Manejo de errores de acceso denegado
                .exceptionHandling(ex -> ex.accessDeniedHandler(deniedHandler()));

        return http.build();
    }

    /**
     * Devuelve el AuthenticationManager que gestionará el login.
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    /**
     * Proveedor que se encarga de cargar usuarios desde BD y validar su contraseña.
     */
    @Bean
    public AuthenticationProvider authenticationProvider(UserDetailsService userDetailsService) {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setPasswordEncoder(passwordEncoder());
        provider.setUserDetailsService(userDetailsService);
        return provider;
    }

    /**
     * Codificador de contraseñas usando BCrypt.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * Manejo cuando un usuario intenta entrar a una página sin permisos.
     */
    @Bean
    public AccessDeniedHandler deniedHandler() {
        return (request, response, auth) -> {
            response.sendRedirect("/error");
        };
    }
}



