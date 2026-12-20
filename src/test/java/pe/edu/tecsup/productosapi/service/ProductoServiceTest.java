package pe.edu.tecsup.productosapi.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pe.edu.tecsup.productosapi.dto.ProductoRequest;
import pe.edu.tecsup.productosapi.dto.ProductoResponse;
import pe.edu.tecsup.productosapi.exception.RecursoNoEncontradoException;
import pe.edu.tecsup.productosapi.mapper.ProductoMapper;
import pe.edu.tecsup.productosapi.model.Categoria;
import pe.edu.tecsup.productosapi.model.Producto;
import pe.edu.tecsup.productosapi.repository.CategoriaRepository;
import pe.edu.tecsup.productosapi.repository.ProductoRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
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

    private Producto producto(Long id, String nombre) {
        Producto p = new Producto();
        p.setId(id);
        p.setNombre(nombre);
        p.setPrecio(new BigDecimal("59.90"));
        p.setStock(10);
        return p;
    }

    private ProductoResponse respuesta(Long id, String nombre) {
        return new ProductoResponse(id, nombre, new BigDecimal("59.90"), 10, "Accesorios");
    }

    @Test
    void buscarProductoQueExiste() {

        // 1. Preparar - Configurar el comportamiento del mock
        Long ID = 1L;
        String NOMBRE = "Mouse";
        Producto mouse = producto(ID,  NOMBRE);

        String NOMBRE_ESPERADO = "Mouse";

        // Intercepcion de Mockito
        when(productoRepository.findById(ID)).thenReturn(Optional.of(mouse));
        when(productoMapper.toResponse(mouse)).thenReturn(respuesta(ID, NOMBRE));

        // 2. Ejecutar
        ProductoResponse resultado = productoService.buscar(ID);

        // 3. Verificar
        assertThat(resultado.id()).isEqualTo(ID);
        assertThat(resultado.nombre()).isEqualTo(NOMBRE_ESPERADO);
    }

    @Test
    void stockBajoObtenerProductos() {

        // 1. Preparar - Configurar el comportamiento del mock
        int MINIMO = 5;
        Producto mouse = producto(1L, "Mouse");
        Producto teclado = producto(2L, "Teclado");

        // Intercepcion de Mockito
        when(productoRepository.buscarConStockBajo(MINIMO)).thenReturn(List.of(mouse, teclado));
        when(productoMapper.toResponse(mouse)).thenReturn(respuesta(1L, "Mouse"));
        when(productoMapper.toResponse(teclado)).thenReturn(respuesta(2L, "Teclado"));

        // 2. Ejecutar
        List<ProductoResponse> resultado = productoService.stockBajo(MINIMO);

        // 3. Verificar
        assertThat(resultado).hasSize(2);
        assertThat(resultado.get(0).nombre()).isEqualTo("Mouse");
        assertThat(resultado.get(1).nombre()).isEqualTo("Teclado");
    }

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

    void crearProductoConSuCategoria() {
        ProductoRequest request = new ProductoRequest(
                "Mouse", new BigDecimal("59.90"), 10, 2L);
        Categoria accesorios = new Categoria();
        accesorios.setId(2L);
        accesorios.setNombre("Accesorios");
        Producto nuevo = producto(null, "Mouse");
        Producto guardado = producto(15L, "Mouse");

        when(categoriaRepository.findById(2L)).thenReturn(Optional.of(accesorios));
        when(productoMapper.toEntity(request)).thenReturn(nuevo);
        when(productoRepository.save(nuevo)).thenReturn(guardado);
        when(productoMapper.toResponse(guardado)).thenReturn(respuesta(15L, "Mouse"));

        ProductoResponse resultado = productoService.crear(request);

        assertThat(resultado.id()).isEqualTo(15L);
        assertThat(nuevo.getCategoria()).isSameAs(accesorios);
        verify(productoRepository).save(nuevo);
    }

}