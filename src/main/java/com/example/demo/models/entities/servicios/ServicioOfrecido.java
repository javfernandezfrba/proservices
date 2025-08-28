package com.example.demo.models.entities.servicios;

import com.example.demo.models.entities.actores.Prestador;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
@Table(name = "servicio_ofrecido")
public class ServicioOfrecido {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "prestador_id")
  private Prestador prestador;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "servicio_id")
  private Servicio servicio;

  @Column
  private Float radioCoberturaEnKms;

  @Column
  private String experiencias;

  @ElementCollection
  @CollectionTable(name = "servicio_ofrecido_foto", joinColumns = @JoinColumn(name = "servicio_ofrecido_id", referencedColumnName = "id"))
  @Column(name = "foto")
  private List<String> fotos;

}
