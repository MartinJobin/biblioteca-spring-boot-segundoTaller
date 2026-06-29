package com.itsqmet.entidad;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Libro {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @NotBlank(message = "El título es obligatorio")
  @Column(unique = true)
  private String titulo;

  @NotBlank(message = "La editorial es obligatoria")
  private String editorial;

  @Min(value = 1, message = "El número de páginas debe ser mayor a 0")
  private int paginas;

  @NotNull(message = "El precio es obligatorio")
  @DecimalMin(value = "0.01", message = "El precio debe ser mayor a 0")
  private Double precio;

  @ManyToOne
  @JoinColumn(name = "id_autor")
  private Autor autor;

  @ManyToMany
  @JoinTable(
    name = "libro_categoria",
    joinColumns = @JoinColumn(name = "id_libro"),
    inverseJoinColumns = @JoinColumn(name = "id_categoria")
  )
  private List<Categoria> categorias = new ArrayList<>();

  @Lob
  @Column(columnDefinition = "LONGBLOB")
  private byte[] imagen;

  // ✅ NUEVO MÉTODO PARA OBTENER LA IMAGEN EN BASE64
  public String getImagenBase64() {
    if (this.imagen != null && this.imagen.length > 0) {
      return "data:image/jpeg;base64," + java.util.Base64.getEncoder().encodeToString(this.imagen);
    }
    return null;
  }

  // Constructor vacío
  public Libro() {}

  // Getters y Setters
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getTitulo() { return titulo; }
  public void setTitulo(String titulo) { this.titulo = titulo; }
  public String getEditorial() { return editorial; }
  public void setEditorial(String editorial) { this.editorial = editorial; }
  public int getPaginas() { return paginas; }
  public void setPaginas(int paginas) { this.paginas = paginas; }
  public Double getPrecio() { return precio; }
  public void setPrecio(Double precio) { this.precio = precio; }
  public Autor getAutor() { return autor; }
  public void setAutor(Autor autor) { this.autor = autor; }
  public List<Categoria> getCategorias() { return categorias; }
  public void setCategorias(List<Categoria> categorias) { this.categorias = categorias; }
  public byte[] getImagen() { return imagen; }
  public void setImagen(byte[] imagen) { this.imagen = imagen; }
}
