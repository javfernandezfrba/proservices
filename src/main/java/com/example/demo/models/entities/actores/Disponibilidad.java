package com.example.demo.models.entities.actores;

import com.example.demo.converters.DiaDeLaSemanaAtributeConverter;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Converter;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.DayOfWeek;
import java.time.LocalDate;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Disponibilidad {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @Column(name = "horaInicio")
  private LocalDate horaInicio;
  @Column(name = "horaFin")
  private LocalDate horaFin;

  @Convert(converter = DiaDeLaSemanaAtributeConverter.class)
  private DayOfWeek dia;

}
