package pe.edu.tecsup.productosapi.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import pe.edu.tecsup.productosapi.dto.ProductoRequest;
import pe.edu.tecsup.productosapi.dto.ProductoResponse;
import pe.edu.tecsup.productosapi.mapper.ProductoMapper;
import pe.edu.tecsup.productosapi.model.Producto;
import pe.edu.tecsup.productosapi.repository.ProductoRepository;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ProductoService {

    private final ProductoRepository repository;
    private final ProductoMapper mapper;

  /*  public ProductoService(ProductoRepository repository, ProductoMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }
*/
    /**
     * Crea un nuevo producto a partir de la solicitud proporcionada
     *
     * @param request la solicitud que contiene los datos del producto a crear
     * @return la respuesta que contiene los datos del producto creado
     */
    public ProductoResponse crear(ProductoRequest request) {
        Producto producto = mapper.toEntity(request);
        return mapper.toResponse(repository.save(producto));
    }

    /**
     * Lista todos los productos disponibles en el repositorio
     * @return
     */
    public List<ProductoResponse> listar() {
        return repository.findAll().stream()
                .map(mapper::toResponse)
                .toList();
    }

    public ProductoResponse buscar(Long id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Producto no encontrado"));
    }



}
