package pe.edu.tecsup.productosapi.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pe.edu.tecsup.productosapi.exception.RecursoNoEncontradoException;
import pe.edu.tecsup.productosapi.mapper.ProductoMapper;
import pe.edu.tecsup.productosapi.repository.CategoriaRepository;
import pe.edu.tecsup.productosapi.repository.ProductoRepository;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductoServiceTest {

    @Mock
    ProductoRepository productoRepository;

    @Mock
    CategoriaRepository categoriaRepository;

    @Mock
    ProductoMapper productoMapper;

    @InjectMocks
    ProductoService productoService;


    @Test
    void buscarProductoQueNoExiste() {

        // 1. Preparar - Configurar el comportamiento del mock

        // Intercepcion de Mockito
        when(productoRepository.findById(999L)).thenReturn(Optional.empty());

        // 2. Ejecutar y 3. Verificar
        assertThatThrownBy(() -> productoService.buscar(999L))
                .isInstanceOf(RecursoNoEncontradoException.class);
                //.hasMessageContaining("Producto 999 no encontrado");
    }


}