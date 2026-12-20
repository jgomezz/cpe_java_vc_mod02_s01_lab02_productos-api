package pe.edu.tecsup.productosapi.dto;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Set;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class ProductoRequestTest {

    private static Validator validator;

    @BeforeAll
    static void setUp() {
        validator = Validation.buildDefaultValidatorFactory().getValidator();

    }

    @Test
    void datosCorrectos(){
        // Preparar
        ProductoRequest request = new ProductoRequest(
                "Mouse inalámbrico", new BigDecimal("59.90"), 10, 1L);

        // Ejecutar
        Set<ConstraintViolation<ProductoRequest>> errores = validator.validate(request);

        // Verificar
        assertThat(errores).isEmpty();




    }
}