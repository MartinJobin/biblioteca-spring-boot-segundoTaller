package inventario.repository;  // ← CAMBIADO

import inventario.entity.Producto;  // ← CAMBIADO
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
