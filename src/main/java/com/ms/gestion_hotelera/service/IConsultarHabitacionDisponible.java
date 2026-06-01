package com.ms.gestion_hotelera.service;

import com.ms.gestion_hotelera.entity.HabitacionEntity;
import com.ms.gestion_hotelera.model.response.ConsultarHabitacionDisponibleResponse;

import java.util.List;

public interface IConsultarHabitacionDisponible {

    List<ConsultarHabitacionDisponibleResponse> consultarHabitaciones();
}

