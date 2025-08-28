package com.example.demo.models.repositories;

import com.example.demo.models.entities.servicios.Servicio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IServicioRepository extends JpaRepository<Servicio, Long> {//jpa me provee una banda de servicios oaaaaaa


}
