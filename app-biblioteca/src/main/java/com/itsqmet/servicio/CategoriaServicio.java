package com.itsqmet.servicio;

import com.itsqmet.entidad.Categoria;
import com.itsqmet.repositorio.CategoriaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CategoriaServicio {
  @Autowired
  private CategoriaRepositorio categoriaRepositorio;

  public List<Categoria> mostrarCategorias() {
    return categoriaRepositorio.findAll();
  }

  public Optional<Categoria> buscarCategoriaPorId(Long id) {
    return categoriaRepositorio.findById(id);
  }

  public Categoria guardarCategoria(Categoria categoria) {
    return categoriaRepositorio.save(categoria);
  }

  public void eliminarCategoria(Long id) {
    categoriaRepositorio.deleteById(id);
  }
}
