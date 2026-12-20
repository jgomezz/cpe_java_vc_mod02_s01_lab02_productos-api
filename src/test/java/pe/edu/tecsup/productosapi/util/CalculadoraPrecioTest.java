package pe.edu.tecsup.productosapi.util;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

// @SpringBootTest
@Slf4j
class CalculadoraPrecioTest {

    @BeforeEach
    void setUp() {
       // log.info("Inicializando CalculadoraPrecioTest");
    }

    @AfterEach
    void tearDown() {
        // log.info("Finalizando CalculadoraPrecioTest");
    }

    @Test
    void aplicarDescuento() {
        // log.info("Ejecutando CalculadoraPrecioTest");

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

    @ParameterizedTest
    @CsvSource({
            "200.00,   0, 200.00",
            "200.00,  10, 180.00",
            "200.00, 100,   0.00",
            " 99.90,  15,  84.91"
    })
    void aplicarDescuentoVariosCasos(String _precioOriginal, int _descuento, String _precioEsperado) {
        log.info("Ejecutando CalculadoraPrecioTest");

        // 1. Preparar
        BigDecimal precioEsperado = new BigDecimal(_precioEsperado);
        BigDecimal precioOriginal = new BigDecimal(_precioOriginal);
        int descuento = _descuento;

        // 2. Ejecutar
        CalculadoraPrecio calculadoraPrecio = new CalculadoraPrecio();
        BigDecimal precioFinal = calculadoraPrecio.aplicarDescuento(precioOriginal, descuento);

        // 3. Verificar
        assertEquals(precioEsperado, precioFinal);

    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 101})
    void aplicarDescuento_rechazaUnPorcentajeFueraDeRango(int porcentaje) {

        CalculadoraPrecio calculadora = new CalculadoraPrecio();

        assertThatThrownBy(() -> calculadora.aplicarDescuento(
                new BigDecimal("200.00"), porcentaje))
                .isInstanceOf(IllegalArgumentException.class);
                //.hasMessageContaining("El porcentaje debe estar entre 0 y 100");
    }



}