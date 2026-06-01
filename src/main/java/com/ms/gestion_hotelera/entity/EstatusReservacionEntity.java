package com.ms.gestion_hotelera.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Table;

@Table(name = "estatus")
public class EstatusReservacionEntity {

    @Column(name = "PENDINETE")
    @Schema(description = "Estado de la habitacion", example = "PENDIENTE")
    private String pendiente;

    @Column(name = "CONFIRMADA")
    @Schema(description = "Estado de la habitacion", example = "CONFIRMADA")
    private String confirmada;

    @Column(name = "CANCELADA")
    @Schema(description = "Estado de la habitacion", example = "CANCELADA")
    private String cancelada;

    @Column(name = "FINALIZADA")
    @Schema(description = "Estado de la habitacion", example = "FINALIZADA")
    private String finalizada;

    public EstatusReservacionEntity() {
    }

    public EstatusReservacionEntity(String pendiente, String confirmada, String cancelada, String finalizada) {
        this.pendiente = pendiente;
        this.confirmada = confirmada;
        this.cancelada = cancelada;
        this.finalizada = finalizada;
    }

    public String getPendiente() {
        return pendiente;
    }

    public void setPendiente(String pendiente) {
        this.pendiente = pendiente;
    }

    public String getConfirmada() {
        return confirmada;
    }

    public void setConfirmada(String confirmada) {
        this.confirmada = confirmada;
    }

    public String getCancelada() {
        return cancelada;
    }

    public void setCancelada(String cancelada) {
        this.cancelada = cancelada;
    }

    public String getFinalizada() {
        return finalizada;
    }

    public void setFinalizada(String finalizada) {
        this.finalizada = finalizada;
    }
}
