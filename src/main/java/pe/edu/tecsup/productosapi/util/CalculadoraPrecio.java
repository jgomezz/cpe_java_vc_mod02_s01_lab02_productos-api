package pe.edu.tecsup.productosapi.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CalculadoraPrecio {

    public BigDecimal aplicarDescuento(BigDecimal precio, int porcentaje) {
        // porcentaje = porcentaje + 1; // Ajustar el porcentaje para calcular el descuento correctamente
        if (porcentaje < 0 || porcentaje > 100) {
            throw new IllegalArgumentException(
                    "El porcentaje debe estar entre 0 y 100");
        }

        BigDecimal descuento = precio.multiply(BigDecimal.valueOf(porcentaje))
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);

        return precio.subtract(descuento);
    }

    /*
    public static void main(String[] args) {
        CalculadoraPrecio calculadora = new CalculadoraPrecio();
        BigDecimal precioOriginal = new BigDecimal("100.00");
        int porcentajeDescuento = 15;

        BigDecimal precioConDescuento = calculadora.aplicarDescuento(precioOriginal, porcentajeDescuento);
        System.out.println("Precio original: " + precioOriginal);
        System.out.println("Porcentaje de descuento: " + porcentajeDescuento + "%");
        System.out.println("Precio con descuento: " + precioConDescuento);
    }
    */

}
