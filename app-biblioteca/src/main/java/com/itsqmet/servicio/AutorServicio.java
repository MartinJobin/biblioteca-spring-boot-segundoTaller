package com.itsqmet.servicio;

import com.itsqmet.entidad.Autor;
import com.itsqmet.repositorio.AutorRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AutorServicio {
  @Autowired
  private AutorRepositorio autorRepositorio;

  public List<Autor> mostrarAutores() {
    return autorRepositorio.findAll();
  }

  public Optional<Autor> buscarAutorPorId(Long id) {
    return autorRepositorio.findById(id);
  }

  public Autor guardarAutor(Autor autor) {
    return autorRepositorio.save(autor);
  }

  public void eliminarAutor(Long id) {
    autorRepositorio.deleteById(id);
  }

  public Autor buscarAutorConLibros(Long id) {
    return autorRepositorio.findById(id).orElse(null);
  }
}
