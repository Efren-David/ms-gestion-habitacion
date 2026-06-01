package com.ms.gestion_hotelera.controller;

import com.ms.gestion_hotelera.model.request.HabitacionRequest;
import com.ms.gestion_hotelera.model.response.ConsultarHabitacionDisponibleResponse;
import com.ms.gestion_hotelera.model.response.HabitacionResponse;
import com.ms.gestion_hotelera.model.response.SuccessResponse;
import com.ms.gestion_hotelera.service.IConsultarHabitacionDisponible;
import com.ms.gestion_hotelera.service.IRegistrarHabitacionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/hotel")
public class HotelController {

    private final IConsultarHabitacionDisponible disponible;
    private final IRegistrarHabitacionService habitacionService;

    public HotelController(IConsultarHabitacionDisponible disponible, IRegistrarHabitacionService habitacionService) {
        this.disponible = disponible;
        this.habitacionService = habitacionService;
    }

    @GetMapping
    public ResponseEntity<SuccessResponse<List<ConsultarHabitacionDisponibleResponse>>> consultarHabitaciones() {
        List<ConsultarHabitacionDisponibleResponse> responseBuilder = disponible.consultarHabitaciones();
        SuccessResponse<List<ConsultarHabitacionDisponibleResponse>> response = new SuccessResponse<>(0, "Consulta Exitosa", responseBuilder);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping("registrar/habitacion")
    public ResponseEntity<SuccessResponse<HabitacionResponse>> registrarHabitacion(@RequestBody HabitacionRequest request) {
        HabitacionResponse responseBuilder = habitacionService.registrarHabitacion(request);
        SuccessResponse<HabitacionResponse> successResponse = new SuccessResponse<>(0, "Registro Exitoso", responseBuilder);
        return ResponseEntity.status(HttpStatus.CREATED).body(successResponse);

    }
}
