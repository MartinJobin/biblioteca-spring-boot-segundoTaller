package com.itsqmet.controlador;

import com.itsqmet.entidad.Autor;
import com.itsqmet.servicio.AutorServicio;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/autores")
public class AutorControlador {
  @Autowired
  private AutorServicio autorServicio;

  @GetMapping
  public String listarAutores(Model model) {
    model.addAttribute("autores", autorServicio.mostrarAutores());
    return "pages/listaAutores";
  }

  @GetMapping("/formulario")
  public String formularioAutor(Model model) {
    model.addAttribute("autor", new Autor());
    model.addAttribute("titulo", "Nuevo Autor");
    return "pages/formularioAutor";
  }

  @PostMapping("/guardar")
  public String guardarAutor(@Valid @ModelAttribute Autor autor, BindingResult result, Model model) {
    if (result.hasErrors()) {
      model.addAttribute("titulo", autor.getId() == null ? "Nuevo Autor" : "Editar Autor");
      return "pages/formularioAutor";
    }
    autorServicio.guardarAutor(autor);
    return "redirect:/autores";
  }

  @GetMapping("/editar/{id}")
  public String editarAutor(@PathVariable Long id, Model model) {
    Optional<Autor> autor = autorServicio.buscarAutorPorId(id);
    if (autor.isPresent()) {
      model.addAttribute("autor", autor.get());
      model.addAttribute("titulo", "Editar Autor");
      return "pages/formularioAutor";
    }
    return "redirect:/autores";
  }

  @GetMapping("/eliminar/{id}")
  public String eliminarAutor(@PathVariable Long id) {
    autorServicio.eliminarAutor(id);
    return "redirect:/autores";
  }

  @GetMapping("/detalle/{id}")
  public String detalleAutor(@PathVariable Long id, Model model) {
    Autor autor = autorServicio.buscarAutorConLibros(id);
    if (autor != null) {
      model.addAttribute("autor", autor);
      return "pages/detalleAutor";
    }
    return "redirect:/autores";
  }
}
