package pe.edu.tecsup.productosapi.dto;

import java.time.LocalDateTime;

public record PedidoResponse(
    Long id,
    LocalDateTime fecha
) {}
