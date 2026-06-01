package com.ms.gestion_hotelera.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "habitacion")
public class HabitacionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    @Schema(description = "ID de la habitacion", example = "1")
    private Long id;

    @Column(name = "NUMERO")
    @Schema(description = "Numero de la habitacion", example = "014")
    private Integer numero;

    @Column(name = "TIPO")
    @Schema(description = "Tipo de habitacion", example = "SIMPLE, DOBLE, SUITE")
    private String tipo;

    @Column(name = "PRECIO_NOCHE")
    @Schema(description = "Precio por noche", example = "$ 1,400.00")
    private BigDecimal precioNovche;

    @Column(name = "CAPACIDAD")
    @Schema(description = "Cpacidad por persona", example = "2")
    private Integer capacidad;

    @Column(name = "DISPONIBLE")
    @Schema(description = "Se encuentra disponible", example = "SI, NO")
    private Boolean disponible;

    @Column(name = "FECHA_REGISTRO")
    @Schema(description = "Fecha el registro", example = "2026-05-24T00:22:13.865363")
    private LocalDateTime fechaRegistro;

    public HabitacionEntity() {
    }

    public HabitacionEntity(Long id, Integer numero, String tipo, BigDecimal precioNovche, Integer capacidad, Boolean disponible, LocalDateTime fechaRegistro) {
        this.id = id;
        this.numero = numero;
        this.tipo = tipo;
        this.precioNovche = precioNovche;
        this.capacidad = capacidad;
        this.disponible = disponible;
        this.fechaRegistro = fechaRegistro;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public BigDecimal getPrecioNovche() {
        return precioNovche;
    }

    public void setPrecioNovche(BigDecimal precioNovche) {
        this.precioNovche = precioNovche;
    }

    public Integer getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(Integer capacidad) {
        this.capacidad = capacidad;
    }

    public Boolean getDisponible() {
        return disponible;
    }

    public void setDisponible(Boolean disponible) {
        this.disponible = disponible;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
}
