package com.itsqmet.controlador;

import com.itsqmet.entidad.Categoria;
import com.itsqmet.servicio.CategoriaServicio;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/categorias")
public class CategoriaControlador {
  @Autowired
  private CategoriaServicio categoriaServicio;

  @GetMapping
  public String listarCategorias(Model model) {
    model.addAttribute("categorias", categoriaServicio.mostrarCategorias());
    return "pages/listaCategorias";
  }

  @GetMapping("/formulario")
  public String formularioCategoria(Model model) {
    model.addAttribute("categoria", new Categoria());
    model.addAttribute("titulo", "Nueva Categoría");
    return "pages/formularioCategoria";
  }

  @PostMapping("/guardar")
  public String guardarCategoria(@Valid @ModelAttribute Categoria categoria, BindingResult result, Model model) {
    if (result.hasErrors()) {
      model.addAttribute("titulo", categoria.getId() == null ? "Nueva Categoría" : "Editar Categoría");
      return "pages/formularioCategoria";
    }
    categoriaServicio.guardarCategoria(categoria);
    return "redirect:/categorias";
  }

  @GetMapping("/editar/{id}")
  public String editarCategoria(@PathVariable Long id, Model model) {
    Optional<Categoria> categoria = categoriaServicio.buscarCategoriaPorId(id);
    if (categoria.isPresent()) {
      model.addAttribute("categoria", categoria.get());
      model.addAttribute("titulo", "Editar Categoría");
      return "pages/formularioCategoria";
    }
    return "redirect:/categorias";
  }

  @GetMapping("/eliminar/{id}")
  public String eliminarCategoria(@PathVariable Long id) {
    categoriaServicio.eliminarCategoria(id);
    return "redirect:/categorias";
  }
}
