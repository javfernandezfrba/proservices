package com.example.demo.dto.output;

import com.example.demo.models.entities.servicios.Tarea;
import lombok.Data;

@Data
public class TareaOutputDTO {
  private Long servicioId;
  private Long id;
  private String nombre;

  public static TareaOutputDTO from(Tarea tarea){
    var dto = new TareaOutputDTO();
    dto.setServicioId(tarea.getServicio().getId());
    dto.setNombre(tarea.getNombre());
    dto.setId(tarea.getId());
    return dto;
  }
}
