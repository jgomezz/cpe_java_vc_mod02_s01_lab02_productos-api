package pe.edu.tecsup.productosapi.util;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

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
    }
}