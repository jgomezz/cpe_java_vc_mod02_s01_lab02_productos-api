package pe.edu.tecsup.productosapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.tecsup.productosapi.model.DetallePedido;

import java.util.List;

public interface DetallePedidoRepository extends JpaRepository<DetallePedido, Long> {

    List<DetallePedido> findByPedidoId(Long pedidoId);
}
