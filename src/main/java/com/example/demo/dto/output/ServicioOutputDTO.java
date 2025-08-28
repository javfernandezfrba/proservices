package com.example.demo.dto.output;

import com.example.demo.models.entities.servicios.Servicio;
import lombok.Setter;

@Setter
public class ServicioOutputDTO {
  private Long id;
  private String nombre;

  public static ServicioOutputDTO from(Servicio servicio){
    var dto = new ServicioOutputDTO();
    dto.setId(servicio.getId());
    dto.setNombre(servicio.getNombre());
    return dto;
  }
}
