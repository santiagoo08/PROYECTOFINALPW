package com.mototodo.mototodo.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
	 /**
     * Configuración de rutas estáticas personalizadas.
     *
     * Este método le dice a Spring Boot que sirva archivos estáticos (imágenes)
     * desde una carpeta externa ubicada en:   /img/
     *
     * IMPORTANTE:
     *  - El path del ResourceHandler SIEMPRE debe comenzar con "/"
     *  - El ResourceLocation para archivos externos DEBE usar "file:/ruta/"
     */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/src/main/resources/static/img/**")
                .addResourceLocations("file:img/");
        
    }
}
