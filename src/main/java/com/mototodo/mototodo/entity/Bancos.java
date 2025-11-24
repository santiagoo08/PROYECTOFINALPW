package com.mototodo.mototodo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidad que representa un banco disponible para financiación de motos.
 * Contiene información como tasa de interés y plazos permitidos.
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "bancos")
public class Bancos {

    /** ID autogenerado del banco */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    /** Nombre del banco */
    private String nombre;

    /** Tasa de interés ofrecida por el banco */
    private double tasa;

    /** Plazo mínimo permitido para créditos */
    private Integer plazoMin;

    /** Plazo máximo permitido para créditos */
    private Integer plazoMax;
}
