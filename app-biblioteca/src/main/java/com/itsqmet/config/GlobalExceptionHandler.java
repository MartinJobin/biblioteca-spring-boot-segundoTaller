package com.itsqmet.config;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.ui.Model;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

  /**
   * Maneja errores de integridad de datos
   * Ej: Duplicados, violación de claves foráneas, etc.
   */
  @ExceptionHandler(DataIntegrityViolationException.class)
  public String handleDataIntegrityViolationException(DataIntegrityViolationException ex, Model model) {
    String mensaje = "Error de integridad de datos: ";

    // Mensajes personalizados según el tipo de error
    if (ex.getMessage().contains("Duplicate entry")) {
      mensaje += "Ya existe un registro con ese valor (ej: título duplicado).";
    } else if (ex.getMessage().contains("foreign key")) {
      mensaje += "No se puede eliminar porque tiene registros relacionados.";
    } else if (ex.getMessage().contains("cannot be null")) {
      mensaje += "Hay campos obligatorios que no pueden estar vacíos.";
    } else {
      mensaje += ex.getMostSpecificCause().getMessage();
    }

    model.addAttribute("error", mensaje);
    return "pages/error";
  }

  /**
   * Maneja errores de validación en formularios
   */
  @ExceptionHandler(MethodArgumentNotValidException.class)
  public String handleValidationException(MethodArgumentNotValidException ex, Model model) {
    String mensaje = "Error de validación: ";

    if (ex.getBindingResult().hasErrors()) {
      mensaje += ex.getBindingResult().getAllErrors().get(0).getDefaultMessage();
    } else {
      mensaje += "Los datos ingresados no son válidos.";
    }

    model.addAttribute("error", mensaje);
    return "pages/error";
  }

  /**
   * Maneja cualquier otro error no especificado
   * Es el "catch-all" de errores
   */
  @ExceptionHandler(Exception.class)
  public String handleException(Exception ex, Model model) {
    model.addAttribute("error", "Ha ocurrido un error inesperado: " + ex.getMessage());
    return "pages/error";
  }
}
