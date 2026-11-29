package pe.edu.tecsup.productosapi.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
public class Producto {

    private Long id;
    private String nombre;
    private BigDecimal precio;
    private Integer stock;

}
