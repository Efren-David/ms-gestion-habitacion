package com.ms.gestion_hotelera.service;

import com.ms.gestion_hotelera.model.request.HabitacionRequest;
import com.ms.gestion_hotelera.model.response.HabitacionResponse;

public interface IRegistrarHabitacionService {

    HabitacionResponse registrarHabitacion(HabitacionRequest request);

}
