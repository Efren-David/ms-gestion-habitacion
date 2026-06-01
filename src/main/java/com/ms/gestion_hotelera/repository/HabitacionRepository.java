package com.ms.gestion_hotelera.repository;

import com.ms.gestion_hotelera.entity.HabitacionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.w3c.dom.stylesheets.LinkStyle;

import java.util.List;

@Repository
public interface HabitacionRepository extends JpaRepository<HabitacionEntity, Long> {

    List<HabitacionEntity> findByDisponibleTrue();

    //Registrar habitacion nueva
//    List<HabitacionEntity> findByNumero(Integer numero);

    HabitacionEntity findByNumero(Integer numero);


}
