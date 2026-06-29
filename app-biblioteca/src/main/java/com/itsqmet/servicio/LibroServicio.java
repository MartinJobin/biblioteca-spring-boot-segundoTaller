package com.itsqmet.servicio;

import com.itsqmet.entidad.Libro;
import com.itsqmet.repositorio.LibroRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class LibroServicio {
  @Autowired
  private LibroRepositorio libroRepositorio;

  public List<Libro> mostrarLibros() {
    return libroRepositorio.findAll();
  }

  public List<Libro> buscarLibroPorTitulo(String titulo) {
    if (titulo == null || titulo.trim().isEmpty()) {
      return libroRepositorio.findAll();
    }
    return libroRepositorio.findByTituloContainingIgnoreCase(titulo);
  }

  public Optional<Libro> buscarLibroPorId(Long id) {
    return libroRepositorio.findById(id);
  }

  public Libro guardarLibro(Libro libro) {
    return libroRepositorio.save(libro);
  }

  public void eliminarLibro(Long id) {
    libroRepositorio.deleteById(id);
  }
}
