package pe.edu.tecsup.productosapi.util;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

// @SpringBootTest
@Slf4j
class CalculadoraPrecioTest {

    @BeforeEach
    void setUp() {
        log.info("Inicializando CalculadoraPrecioTest");
    }

    @AfterEach
    void tearDown() {
        log.info("Finalizando CalculadoraPrecioTest");
    }

    @Test
    void aplicarDescuento() {
        log.info("Ejecutando CalculadoraPrecioTest");

        // 1. Preparar
        BigDecimal PRECIO_ESPERADO = new BigDecimal("90.00");
        BigDecimal precioOriginal = new BigDecimal("100.00");
        int descuento = 10; // 10% de descuento

        // 2. Ejecutar
        CalculadoraPrecio calculadoraPrecio = new CalculadoraPrecio();
        BigDecimal precioFinal = calculadoraPrecio.aplicarDescuento(precioOriginal, descuento);

        // 3. Verificar
        assertEquals(PRECIO_ESPERADO, precioFinal);

    }
}