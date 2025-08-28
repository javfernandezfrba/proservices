package com.example.demo.models.repositories;

import com.example.demo.models.entities.servicios.Tarea;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ITareaRepository extends JpaRepository<Tarea, Long> {

}
