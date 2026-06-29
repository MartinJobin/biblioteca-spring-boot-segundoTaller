package com.itsqmet.controlador;

import com.itsqmet.entidad.Libro;
import com.itsqmet.servicio.LibroServicio;
import com.itsqmet.servicio.AutorServicio;
import com.itsqmet.servicio.CategoriaServicio;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Optional;

@Controller
@RequestMapping("/libros")
public class LibroControlador {
  @Autowired
  private LibroServicio libroServicio;
  @Autowired
  private AutorServicio autorServicio;
  @Autowired
  private CategoriaServicio categoriaServicio;

  @GetMapping
  public String listarLibros(@RequestParam(name = "buscarLibro", required = false, defaultValue = "") String buscarLibro, Model model) {
    model.addAttribute("libros", libroServicio.buscarLibroPorTitulo(buscarLibro));
    model.addAttribute("buscarLibro", buscarLibro);
    return "pages/listaLibros";
  }

  @GetMapping("/formulario")
  public String formularioLibro(Model model) {
    model.addAttribute("libro", new Libro());
    model.addAttribute("autores", autorServicio.mostrarAutores());
    model.addAttribute("categorias", categoriaServicio.mostrarCategorias());
    model.addAttribute("titulo", "Nuevo Libro");
    return "pages/formularioLibro";
  }

  @PostMapping("/guardar")
  public String guardarLibro(@Valid @ModelAttribute Libro libro, BindingResult result,
                             @RequestParam("file") MultipartFile file, Model model) {
    if (result.hasErrors()) {
      model.addAttribute("autores", autorServicio.mostrarAutores());
      model.addAttribute("categorias", categoriaServicio.mostrarCategorias());
      model.addAttribute("titulo", libro.getId() == null ? "Nuevo Libro" : "Editar Libro");
      return "pages/formularioLibro";
    }
    try {
      if (!file.isEmpty()) {
        libro.setImagen(file.getBytes());
      }
      libroServicio.guardarLibro(libro);
    } catch (IOException e) {
      e.printStackTrace();
    }
    return "redirect:/libros";
  }

  @GetMapping("/editar/{id}")
  public String editarLibro(@PathVariable Long id, Model model) {
    Optional<Libro> libro = libroServicio.buscarLibroPorId(id);
    if (libro.isPresent()) {
      model.addAttribute("libro", libro.get());
      model.addAttribute("autores", autorServicio.mostrarAutores());
      model.addAttribute("categorias", categoriaServicio.mostrarCategorias());
      model.addAttribute("titulo", "Editar Libro");
      return "pages/formularioLibro";
    }
    return "redirect:/libros";
  }

  @GetMapping("/eliminar/{id}")
  public String eliminarLibro(@PathVariable Long id) {
    libroServicio.eliminarLibro(id);
    return "redirect:/libros";
  }
}
