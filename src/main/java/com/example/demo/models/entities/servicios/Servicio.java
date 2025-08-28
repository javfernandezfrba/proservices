package com.example.demo.models.entities.servicios;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name= "servicio") //seteamos el nombre de la tabla correspondiente a la clase
public class Servicio {
  @Id //seteo mi primari key
  @GeneratedValue(strategy = GenerationType.IDENTITY) //delega la responsabilidad de generar el id a la base de manera autoincremental
  private Long id;

  @Column(name = "name", nullable = false) // es buena practica setear el nombre de la columna en el @ para futuros cambios en el atributo del objeto
  //convierte el tipo de dato por una tabla de equivalencia directa ojo!!
  private String nombre;

  @OneToMany(mappedBy = "servicio") //referencio el nombre del atributo que mapeo del otro lado
  private List<Tarea> tareas;
}
