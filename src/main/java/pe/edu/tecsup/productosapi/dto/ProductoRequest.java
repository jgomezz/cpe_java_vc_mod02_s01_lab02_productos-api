package pe.edu.tecsup.productosapi.dto;

import java.math.BigDecimal;

public record ProductoRequest(String nombre, BigDecimal precio, Integer stock) {
}
