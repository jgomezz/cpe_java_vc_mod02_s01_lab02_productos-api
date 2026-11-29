package pe.edu.tecsup.productosapi.controller;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import pe.edu.tecsup.productosapi.dto.ProductoRequest;
import pe.edu.tecsup.productosapi.dto.ProductoResponse;
import pe.edu.tecsup.productosapi.service.ProductoService;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
    }

    /**
     * Crea un nuevo producto a partir de la solicitud proporcionada
     *
     * @param request la solicitud que contiene los datos del producto a crear
     * @return la respuesta que contiene los datos del producto creado
     */
    @PostMapping
    public ResponseEntity<ProductoResponse> crear(@RequestBody ProductoRequest request) {
        ProductoResponse creado = service.crear(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    /**
     * Lista todos los productos disponibles en el repositorio
     *
     * @return
     */
    @GetMapping
    public List<ProductoResponse> listar() {
        return service.listar();
    }


    /**
     * Busca un producto por su ID
     *
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public ProductoResponse buscar(@PathVariable Long id) {
        return service.buscar(id);

    }
}
