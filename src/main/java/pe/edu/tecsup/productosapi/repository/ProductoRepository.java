package pe.edu.tecsup.productosapi.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pe.edu.tecsup.productosapi.model.Producto;

import java.util.List;

@Repository
public interface ProductoRepository  extends JpaRepository<Producto, Long> {

    @Override
    @EntityGraph(attributePaths = "categoria")
    Page<Producto> findAll(Pageable pageable);

    @EntityGraph(attributePaths = "categoria")
    Page<Producto> findByNombreContainingIgnoreCase(String nombre, Pageable pageable);

    @EntityGraph(attributePaths = "categoria")
    Page<Producto> findByCategoriaId(Long categoriaId, Pageable pageable);

    @Query("""
            SELECT p FROM Producto p JOIN FETCH p.categoria
            WHERE p.stock <= :minimo
            ORDER BY p.stock ASC
            """)
    List<Producto> buscarConStockBajo(@Param("minimo") int minimo);


}
