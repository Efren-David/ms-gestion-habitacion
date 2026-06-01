package com.ms.gestion_hotelera.model.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class HabitacionResponse {

    @Schema(description = "Numero de la habitacion", example = "014")
    private Integer numero;


    @Schema(description = "Tipo de habitacion", example = "SIMPLE, DOBLE, SUITE")
    private String tipo;


    @Schema(description = "Precio por noche", example = "$ 1,400.00")
    private BigDecimal precioNovche;


    @Schema(description = "Cpacidad por persona", example = "2")
    private Integer capacidad;


    @Schema(description = "Se encuentra disponible", example = "1 = SI, 0 = NO")
    private Boolean disponible;


    @Schema(description = "Fecha el registro", example = "2026-05-24T00:22:13.865363")
    private LocalDateTime fechaRegistro;

    public HabitacionResponse() {
    }

    public HabitacionResponse(Integer numero,
                              String tipo,
                              BigDecimal precioNovche,
                              Integer capacidad,
                              Boolean disponible,
                              LocalDateTime fechaRegistro) {
        this.numero = numero;
        this.tipo = tipo;
        this.precioNovche = precioNovche;
        this.capacidad = capacidad;
        this.disponible = disponible;
        this.fechaRegistro = fechaRegistro;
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
