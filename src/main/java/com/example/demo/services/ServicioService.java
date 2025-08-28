package com.example.demo.services;

import com.example.demo.dto.input.ServicioInputDTO;
import com.example.demo.dto.input.TareaInputDTO;
import com.example.demo.dto.output.ServicioOutputDTO;
import com.example.demo.dto.output.TareaOutputDTO;
import com.example.demo.models.entities.servicios.Servicio;
import com.example.demo.models.entities.servicios.Tarea;
import com.example.demo.models.repositories.IServicioRepository;
import com.example.demo.models.repositories.ITareaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServicioService implements IServicioService{
  private IServicioRepository servicioRepository;
  private ITareaRepository tareaRepository;

  public ServicioService(IServicioRepository servicioRepository, ITareaRepository tareaRepository){
    this.servicioRepository = servicioRepository;
    this.tareaRepository = tareaRepository;
  }

  @Override
  public List<ServicioOutputDTO> buscarTodos() {
    List<Servicio> servicios = this.servicioRepository.findAll();
    return servicios.stream().map(ServicioOutputDTO::from).toList();
  }

  @Override
  public Long agregarServicio(ServicioInputDTO servicioInputDTO) {
    Servicio nuevoServicio = new Servicio();
    nuevoServicio.setNombre(servicioInputDTO.getNombre());

    this.servicioRepository.save(nuevoServicio);

    return nuevoServicio.getId();
  }

  @Override
  public List<TareaOutputDTO> agregarTareasAServicio(Long servicioId, List<TareaInputDTO> tareasInputDTO) {
    Servicio servicio = this.servicioRepository
        .findById(servicioId)
        .orElseThrow(( )-> new RuntimeException("servicio no encontrado: "+ servicioId));

    List<Tarea> tareas = tareasInputDTO.stream()
        .map(tareaInputDTO -> {
          Tarea tarea = new Tarea();
          tarea.setNombre(tareaInputDTO.getDescripcion());
          tarea.setServicio(servicio);
          return tarea;
        })
        .toList();

    List<Tarea> tareasGuardadas = this.tareaRepository.saveAll(tareas);

    return  tareasGuardadas.stream()
        .map(TareaOutputDTO::from)
        .toList();
  }

  @Override
  public List<TareaOutputDTO> obtenerTareasDeServicio(Long servicioId) {
    Servicio servicio = this.servicioRepository.findById(servicioId)
        .orElseThrow(( )-> new RuntimeException("servicio no encontrado: "+ servicioId));

    return servicio.getTareas().stream()
        .map(TareaOutputDTO::from)
        .toList();
  }
}
