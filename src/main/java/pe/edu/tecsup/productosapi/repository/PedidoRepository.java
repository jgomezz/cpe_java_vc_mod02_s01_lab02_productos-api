package pe.edu.tecsup.productosapi.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.tecsup.productosapi.model.Pedido;

import java.util.List;
import java.util.Optional;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    @EntityGraph(attributePaths = {"cliente", "detalles", "detalles.producto"})
    Optional<Pedido> findWithDetallesById(Long id);

    @EntityGraph(attributePaths = "cliente")
    List<Pedido> findByClienteId(Long clienteId);
}
