package pe.edu.tecsup.productosapi.dto;

public record ItemPedidoRequest(
    Long productoId,
    Integer cantidad
) {}
