package com.ms.gestion_hotelera.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "cliente")
public class ClienteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID del cliente", example = "1")
    @Column(name = "ID")
    private Long id;

    @Column(name = "NOMBRE")
    @Schema(description = "Nombre del cliente", example = "Helena Gonzalez Galvan")
    private String nombre;

    @Column(name = "CORREO")
    @Schema(description = "Coreo del cliente", example = "helenagonzalez@gmail.com")
    private String correo;

    @Column(name = "NUMERO_TELEFONICO")
    @Schema(description = "Numero del cliente", example = "5599887711")
    private String numeroTelefonico;

    @Column(name = "FECHA_REGISTRO")
    @Schema(description = "Fecha del registro", example = "2026-05-24T00:22:13.865363")
    private LocalDateTime fechaRegistro;


    @OneToMany(mappedBy = "cliente")
    private List<ReservacionEntity> reservaciones;


    public ClienteEntity() {
    }

    public ClienteEntity(Long id, String nombre, String correo, String numeroTelefonico, LocalDateTime fechaRegistro, List<ReservacionEntity> reservaciones) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.numeroTelefonico = numeroTelefonico;
        this.fechaRegistro = fechaRegistro;
        this.reservaciones = reservaciones;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getNumeroTelefonico() {
        return numeroTelefonico;
    }

    public void setNumeroTelefonico(String numeroTelefonico) {
        this.numeroTelefonico = numeroTelefonico;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public List<ReservacionEntity> getReservaciones() {
        return reservaciones;
    }

    public void setReservaciones(List<ReservacionEntity> reservaciones) {
        this.reservaciones = reservaciones;
    }
}
