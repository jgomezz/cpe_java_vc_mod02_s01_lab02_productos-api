package pe.edu.tecsup.productosapi.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.tecsup.productosapi.dto.ProductoRequest;
import pe.edu.tecsup.productosapi.dto.ProductoResponse;
import pe.edu.tecsup.productosapi.exception.RecursoNoEncontradoException;
import pe.edu.tecsup.productosapi.mapper.ProductoMapper;
import pe.edu.tecsup.productosapi.model.Categoria;
import pe.edu.tecsup.productosapi.model.Producto;
import pe.edu.tecsup.productosapi.repository.CategoriaRepository;
import pe.edu.tecsup.productosapi.repository.ProductoRepository;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
@Service
@Transactional(readOnly = true)
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;
    private final ProductoMapper mapper;

    /**
     * Crea un nuevo producto a partir de la solicitud proporcionada
     *
     * @param request la solicitud que contiene los datos del producto a crear
     * @return la respuesta que contiene los datos del producto creado
     */
    @Transactional
    public ProductoResponse crear(ProductoRequest request) {

        Categoria categoria = categoriaRepository.findById(request.categoriaId())
                .orElseThrow(() -> {
                    log.warn("Categoría {} no encontrada", request.categoriaId());
                    return new RecursoNoEncontradoException(
                            "Categoría " + request.categoriaId() + " no encontrada");
                });

        Producto producto = mapper.toEntity(request);
        producto.setCategoria(categoria);

        Producto guardado = productoRepository.save(producto);
        log.info("Producto creado: {}", guardado);

        return mapper.toResponse(guardado);
    }

    /**
     * Lista los productos paginados disponibles en el repositorio
     * @param pageable
     * @return
     */
    public Page<ProductoResponse> listar(String nombre, Long categoriaId, Pageable pageable) {
        log.debug("Listando productos, página {}", pageable.getPageNumber());

        Page<Producto> pagina;

        if (nombre != null && !nombre.isBlank()) {
            pagina = productoRepository.findByNombreContainingIgnoreCase(nombre, pageable);
        } else if (categoriaId != null) {
            pagina = productoRepository.findByCategoriaId(categoriaId, pageable);
        } else {
            pagina = productoRepository.findAll(pageable);
        }

        return pagina.map(mapper::toResponse);
    }

    /**
     * Busca un producto por su ID
     *
     * @param id
     * @return
     */
    public ProductoResponse buscar(Long id) {
        return productoRepository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> {
                    log.warn("Producto {} no encontrado", id);
                    return new RecursoNoEncontradoException(
                            "Producto " + id + " no encontrado");
                });

    }

    /**
     * Actualiza un producto existente
     *
     * @param id      el ID del producto a actualizar
     * @param request los nuevos datos del producto
     * @return la respuesta con los datos del producto actualizado
     */
    @Transactional
    public ProductoResponse actualizar(Long id, ProductoRequest request) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Producto {} no encontrado para actualizar", id);
                    return new RecursoNoEncontradoException(
                            "Producto " + id + " no encontrado");
                });

        mapper.updateEntity(request, producto);
        Producto actualizado = productoRepository.save(producto);
        log.info("Producto actualizado: {}", actualizado.getId());

        return mapper.toResponse(actualizado);
    }

    /**
     * Busca productos con stock bajo
     *
     * @param minimo el stock mínimo para considerar un producto como "bajo"
     * @return una lista de respuestas de productos con stock bajo
     */
    public List<ProductoResponse> stockBajo(int minimo) {
        return productoRepository.buscarConStockBajo(minimo).stream()
                .map(mapper::toResponse)
                .toList();
    }


}
