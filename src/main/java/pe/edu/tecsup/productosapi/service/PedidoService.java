package pe.edu.tecsup.productosapi.service;

import pe.edu.tecsup.productosapi.dto.PedidoRequest;
import pe.edu.tecsup.productosapi.dto.PedidoResponse;
import pe.edu.tecsup.productosapi.exception.ClienteNoEncontradoException;
import pe.edu.tecsup.productosapi.mapper.PedidoMapper;
import pe.edu.tecsup.productosapi.model.Cliente;
import pe.edu.tecsup.productosapi.model.DetallePedido;
import pe.edu.tecsup.productosapi.model.Pedido;
import pe.edu.tecsup.productosapi.model.Producto;
import pe.edu.tecsup.productosapi.repository.ClienteRepository;
import pe.edu.tecsup.productosapi.repository.PedidoRepository;
import pe.edu.tecsup.productosapi.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProductoRepository productoRepository;
    private final PedidoMapper pedidoMapper;

    @Transactional
    public PedidoResponse crearPedido(PedidoRequest request) {
        log.info("Creando pedido para el cliente ID: {}", request.clienteId());

        // 1. Validar cliente
        Cliente cliente = clienteRepository.findById(request.clienteId())
                .orElseThrow(() -> new ClienteNoEncontradoException("Cliente " + request.clienteId() + " no encontrado"));

        // 2. Crear entidad base
        Pedido pedido = pedidoMapper.toEntity(request);
        pedido.setCliente(cliente);
        pedido.setFecha(LocalDateTime.now());
        pedido.setTotal(BigDecimal.ZERO);

        BigDecimal totalAcumulado = BigDecimal.ZERO;

        // 3. Procesar ítems y validar productos
        for (var itemReq : request.items()) {
            Producto producto = productoRepository.findById(itemReq.productoId())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado: " + itemReq.productoId()));

            DetallePedido detalle = new DetallePedido();
            detalle.setProducto(producto);
            detalle.setCantidad(itemReq.cantidad());
            detalle.setPrecioUnitario(producto.getPrecio());
            
            BigDecimal subtotal = producto.getPrecio().multiply(BigDecimal.valueOf(itemReq.cantidad()));
            totalAcumulado = totalAcumulado.add(subtotal);

            pedido.agregarDetalle(detalle);
        }

        pedido.setTotal(totalAcumulado);

        // 4. Persistir
        Pedido pedidoGuardado = pedidoRepository.save(pedido);
        return pedidoMapper.toResponse(pedidoGuardado);
    }
}
