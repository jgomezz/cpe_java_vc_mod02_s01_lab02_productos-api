package pe.edu.tecsup.productosapi.dto;

import java.math.BigDecimal;

public record ProductoResponse(Long id, String nombre, BigDecimal precio,
                               Integer stock, String categoria) {
}
