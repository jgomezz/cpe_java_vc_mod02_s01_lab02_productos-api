package pe.edu.tecsup.productosapi.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record PedidoRequest(
        @NotNull(message = "El clienteId es obligatorio") Long clienteId,
        @NotEmpty(message = "El pedido debe tener al menos un item")
        List<@Valid ItemPedidoRequest> items) {

}
