package com.ms.gestion_hotelera.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import org.springframework.cglib.core.Local;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "reservacion")
public class ReservacionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    @Schema(description = "ID de la reservacion", example = "1")
    private Long id;

    @Column(name = "FECHA_ENTRADA")
    @Schema(description = "Fecha entrada", example = "2026-05-24T00:22:13.865363")
    private LocalDateTime fechaEntrada;

    @Column(name = "FECHA_SALIDA")
    @Schema(description = "Fecha salida", example = "2026-05-24T00:25:02.000927")
    private LocalDateTime fechaSalida;

    @Column(name = "TOTAL")
    @Schema(description = "Total a pagar por la habitacion", example = "$ 1,400.00")
    private BigDecimal total;


    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private ClienteEntity cliente;

    @ManyToOne
    @JoinColumn(name = "habitacion_id")
    private HabitacionEntity habitacion;

    public ReservacionEntity() {
    }

    public ReservacionEntity(Long id,
                             LocalDateTime fechaEntrada,
                             LocalDateTime fechaSalida,
                             BigDecimal total,
                             ClienteEntity cliente,
                             HabitacionEntity habitacion) {
        this.id = id;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.total = total;
        this.cliente = cliente;
        this.habitacion = habitacion;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getFechaEntrada() {
        return fechaEntrada;
    }

    public void setFechaEntrada(LocalDateTime fechaEntrada) {
        this.fechaEntrada = fechaEntrada;
    }

    public LocalDateTime getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(LocalDateTime fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public ClienteEntity getCliente() {
        return cliente;
    }

    public void setCliente(ClienteEntity cliente) {
        this.cliente = cliente;
    }

    public HabitacionEntity getHabitacion() {
        return habitacion;
    }

    public void setHabitacion(HabitacionEntity habitacion) {
        this.habitacion = habitacion;
    }
}
