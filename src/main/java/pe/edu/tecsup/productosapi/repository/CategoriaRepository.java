package pe.edu.tecsup.productosapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.tecsup.productosapi.model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}
