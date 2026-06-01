package com.ms.gestion_hotelera.service.impl;

import com.ms.gestion_hotelera.entity.HabitacionEntity;
import com.ms.gestion_hotelera.model.request.HabitacionRequest;
import com.ms.gestion_hotelera.model.response.HabitacionResponse;
import com.ms.gestion_hotelera.repository.HabitacionRepository;
import com.ms.gestion_hotelera.service.IRegistrarHabitacionService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RegistrarHabitacionServiceImpl implements IRegistrarHabitacionService {

    private final HabitacionRepository habitacionRepository;

    public RegistrarHabitacionServiceImpl(HabitacionRepository habitacionRepository) {
        this.habitacionRepository = habitacionRepository;
    }

    @Override
    public HabitacionResponse registrarHabitacion(HabitacionRequest request) {

        if (request.getNumero() == null) {
            throw new IllegalArgumentException("El numero debe de ser obligatorio");
        }

        HabitacionEntity habitacionEntity = habitacionRepository.findByNumero(request.getNumero());
//        if (!habitacionEntity.isEmpty()) {
        if (habitacionEntity != null) {
            throw new IllegalArgumentException("El nuemro ya existe");
        }

        HabitacionEntity habitacion = new HabitacionEntity();

        habitacion.setCapacidad(request.getCapacidad());
        habitacion.setNumero(request.getNumero());
        habitacion.setTipo(request.getTipo());
        habitacion.setDisponible(request.getDisponible());
        habitacion.setFechaRegistro(request.getFechaRegistro());
        habitacion.setPrecioNovche(request.getPrecioNovche());

        HabitacionEntity guarda = habitacionRepository.save(habitacion);

        HabitacionResponse response = new HabitacionResponse();

        response.setCapacidad(guarda.getCapacidad());
        response.setDisponible(guarda.getDisponible());
        response.setTipo(guarda.getTipo());
        response.setPrecioNovche(guarda.getPrecioNovche());
        response.setFechaRegistro(guarda.getFechaRegistro());
        response.setNumero(guarda.getNumero());


        return response;
    }
}
