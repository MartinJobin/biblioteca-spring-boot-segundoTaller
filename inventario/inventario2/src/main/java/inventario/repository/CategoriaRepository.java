package inventario2.repository;  // ← CAMBIADO

import inventario2.entity.Categoria;  // ← CAMBIADO
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}
