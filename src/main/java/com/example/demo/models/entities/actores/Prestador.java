package com.example.demo.models.entities.actores;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "prestador")
public class Prestador {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "nombre", columnDefinition = "VARCHAR(50)")
  private String nombre;
  @Column(name = "apellido", columnDefinition = "VARCHAR(50)")
  private String apellido;
  @Column(name = "foto")
  private String foto;
  @Column(name = "fechaNacimiento")
  private LocalDate fechaNacimiento;
  @Enumerated(EnumType.STRING)
  private TipoDocumento tipoDocumento;
  @Column(name = "nroDocumento")
  private String nroDocumento;
  @Column(name = "cuitDuil")
  private String cuitDuil;

  //como tengo una coleccion de string se mapea distinto
  @ElementCollection
  @CollectionTable(name = "prestador_emails", joinColumns = @JoinColumn(name = "prestador_id", referencedColumnName = "id"))
  //cuando tentgo una coleccio de datos no representados por clases persistente usamos elementcollection+collectiontable que va a tener su respectiva fk
  @Column(name = "email")
  private List<String> emails;

  @ElementCollection
  @CollectionTable(name = "prestador_telefono", joinColumns = @JoinColumn(name = "prestador_id", referencedColumnName = "id"))
  @Column(name = "telefono")
  private List<String> telefonos;

  @OneToMany
  @JoinColumn(name = "prestador_id")
  private List<Disponibilidad> disponibilidades;
}
