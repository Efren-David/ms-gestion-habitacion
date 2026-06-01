package com.ms.gestion_hotelera.model.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

public class ConsultarHabitacionDisponibleResponse {

    @Schema(description = "Numero de la habitacion", example = "014")
    private Integer numero;

    @Schema(description = "Tipo de habitacion", example = "SIMPLE, DOBLE, SUITE")
    private String tipo;

    @Schema(description = "Precio por noche", example = "$ 1,400.00")
    private BigDecimal precioNovche;

    @Schema(description = "Cpacidad por persona", example = "2")
    private Integer capacidad;

    public ConsultarHabitacionDisponibleResponse() {
    }

    public ConsultarHabitacionDisponibleResponse(Integer numero, String tipo, BigDecimal precioNovche, Integer capacidad) {
        this.numero = numero;
        this.tipo = tipo;
        this.precioNovche = precioNovche;
        this.capacidad = capacidad;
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
}
