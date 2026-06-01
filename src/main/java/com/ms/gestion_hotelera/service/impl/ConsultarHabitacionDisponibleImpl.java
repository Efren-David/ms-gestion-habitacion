package com.ms.gestion_hotelera.service.impl;

import com.ms.gestion_hotelera.entity.HabitacionEntity;
import com.ms.gestion_hotelera.model.response.ConsultarHabitacionDisponibleResponse;
import com.ms.gestion_hotelera.repository.HabitacionRepository;
import com.ms.gestion_hotelera.service.IConsultarHabitacionDisponible;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ConsultarHabitacionDisponibleImpl implements IConsultarHabitacionDisponible {

    private final HabitacionRepository habitacionRepository;

    public ConsultarHabitacionDisponibleImpl(HabitacionRepository habitacionRepository) {
        this.habitacionRepository = habitacionRepository;
    }

    @Override
    public List<ConsultarHabitacionDisponibleResponse> consultarHabitaciones() {
        List<HabitacionEntity> habitaciones = habitacionRepository.findByDisponibleTrue();
//        List<HabitacionEntity> habitaciones = habitacionRepository.findAll();

        List<ConsultarHabitacionDisponibleResponse> disponibleResponses = new ArrayList<>();

        for (HabitacionEntity habitacionEntity : habitaciones) {
            ConsultarHabitacionDisponibleResponse response = new ConsultarHabitacionDisponibleResponse();
            response.setNumero(habitacionEntity.getNumero());
            response.setTipo(habitacionEntity.getTipo());
            response.setPrecioNovche(habitacionEntity.getPrecioNovche());
            response.setCapacidad(habitacionEntity.getCapacidad());


            disponibleResponses.add(response);

        }

        return disponibleResponses;
    }
}
