package com.example.demo.controllers;

import com.example.demo.dto.input.TareaInputDTO;
import com.example.demo.dto.output.ServicioOutputDTO;
import com.example.demo.dto.output.TareaOutputDTO;
import com.example.demo.services.IServicioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public class ServicioController {
  private final IServicioService servicioService;

  public ServicioController(IServicioService servicioService) {
    this.servicioService = servicioService;
  }

  @GetMapping
  public ResponseEntity<List<ServicioOutputDTO>> obtenerTodosLosServicios() {
    List<ServicioOutputDTO> servicios = servicioService.buscarTodos();
    return ResponseEntity.ok(servicios);
  }

  @PostMapping("/{id}/tareas")
  public ResponseEntity<List<TareaOutputDTO>> crearTareasParaServicio(
      @PathVariable("id") Long servicioId,
      @RequestBody List<TareaInputDTO> tareasInputDTO
  ) {
    List<TareaOutputDTO> tareasCreadas = servicioService.agregarTareasAServicio(servicioId, tareasInputDTO);
    return ResponseEntity.ok(tareasCreadas);
  }

  @GetMapping("/{id}/tareas")
  public  ResponseEntity<List<TareaOutputDTO>> obtenerTaresDeServicio(@PathVariable("id") Long servicioId){
    List<TareaOutputDTO> tareas = servicioService.obtenerTareasDeServicio(servicioId);
    return ResponseEntity.ok(tareas);
  }
}
