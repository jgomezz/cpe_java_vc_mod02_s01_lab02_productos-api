package pe.edu.tecsup.productosapi.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import pe.edu.tecsup.productosapi.dto.ProductoRequest;
import pe.edu.tecsup.productosapi.dto.ProductoResponse;
import pe.edu.tecsup.productosapi.mapper.ProductoMapper;
import pe.edu.tecsup.productosapi.model.Producto;
import pe.edu.tecsup.productosapi.repository.ProductoRepository;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
@Service
public class ProductoService {

    private final ProductoRepository repository;
    private final ProductoMapper mapper;

    /**
     * Crea un nuevo producto a partir de la solicitud proporcionada
     *
     * @param request la solicitud que contiene los datos del producto a crear
     * @return la respuesta que contiene los datos del producto creado
     */
    public ProductoResponse crear(ProductoRequest request) {
        Producto producto = mapper.toEntity(request);

        Producto guardado = repository.save(producto);
        log.info("Producto creado: {}", guardado);

        return mapper.toResponse(guardado);
    }

    /**
     * Lista todos los productos disponibles en el repositorio
     * @return
     */
    public List<ProductoResponse> listar() {
        log.debug("Listando productos");
        return repository.findAll().stream()
                .map(mapper::toResponse)
                .toList();
    }

    /**
     * Busca un producto por su ID
     *
     * @param id
     * @return
     */
    public ProductoResponse buscar(Long id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> {
                    log.warn("Producto {} no encontrado", id);
                    return new ResponseStatusException(
                            HttpStatus.NOT_FOUND, "Producto no encontrado");
                });

    }



}
