package com.example.demo.services;

import com.example.demo.dto.input.ServicioInputDTO;
import com.example.demo.dto.input.TareaInputDTO;
import com.example.demo.dto.output.ServicioOutputDTO;
import com.example.demo.dto.output.TareaOutputDTO;

import java.util.List;

public interface IServicioService {
  List<ServicioOutputDTO> buscarTodos();
  Long agregarServicio(ServicioInputDTO servicioInputDTO);
  List<TareaOutputDTO> agregarTareasAServicio(Long servicioId, List<TareaInputDTO> tareasInputDTO);
  List<TareaOutputDTO> obtenerTareasDeServicio(Long servicioId);
}
