package com.itsqmet.entidad;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Autor {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @NotBlank(message = "El nombre es obligatorio")
  @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
  private String nombre;

  @NotBlank(message = "La nacionalidad es obligatoria")
  private String nacionalidad;

  @NotNull(message = "La fecha de nacimiento es obligatoria")
  @DateTimeFormat(pattern = "yyyy-MM-dd")
  private Date fechaNacimiento;

  @OneToMany(mappedBy = "autor", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
  private List<Libro> libros = new ArrayList<>();

  // Constructor vacío
  public Autor() {}

  // Getters y Setters
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getNombre() { return nombre; }
  public void setNombre(String nombre) { this.nombre = nombre; }
  public String getNacionalidad() { return nacionalidad; }
  public void setNacionalidad(String nacionalidad) { this.nacionalidad = nacionalidad; }
  public Date getFechaNacimiento() { return fechaNacimiento; }
  public void setFechaNacimiento(Date fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }
  public List<Libro> getLibros() { return libros; }
  public void setLibros(List<Libro> libros) { this.libros = libros; }

  // Método helper para agregar libro
  public void addLibro(Libro libro) {
    libros.add(libro);
    libro.setAutor(this);
  }
}
