package com.mototodo.mototodo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Entidad que representa una moto dentro del catálogo de MotoTodo.
 * Contiene información técnica, descripciones, precio e imagen.
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Table(name = "motos")
public class Motos {

    /** ID autogenerado de la moto */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_moto")
    private Long id;

    /** Nombre o modelo de la moto */
    private String nombre;

    /** Descripción extendida (límite 1000 caracteres) */
    @Column(length = 1000)
    private String descripcionlarga;

    /** Descripción corta (límite 250 caracteres) */
    @Column(length = 250)
    private String descripcioncorta;

    /** Cilindraje o tipo de motor */
    private String motor;

    /** Potencia especificada por el fabricante */
    private String potencia;

    /** Tipo de frenos instalados */
    private String frenos;

    /** Precio en moneda local */
    private Double precio;

    /** Ruta relativa o URL de la imagen asociada */
    private String imagen_url;

    public String getImagen_url() {
        return imagen_url;
    }

    public void setImagen_url(String imagen_url) {
        this.imagen_url = imagen_url;
    }
}

