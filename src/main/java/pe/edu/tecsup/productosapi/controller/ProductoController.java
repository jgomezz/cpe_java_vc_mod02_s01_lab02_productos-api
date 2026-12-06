package pe.edu.tecsup.productosapi.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import pe.edu.tecsup.productosapi.dto.ProductoRequest;
import pe.edu.tecsup.productosapi.dto.ProductoResponse;
import pe.edu.tecsup.productosapi.service.ProductoService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoService service;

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
    public Page<ProductoResponse> listar(
            @RequestParam(required = false) String nombre,
            @RequestParam(required = false) Long categoriaId,
            @PageableDefault(size = 5, sort = "nombre") Pageable pageable) {
        return service.listar(nombre, categoriaId, pageable);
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

    /**
     * Actualiza un producto existente
     *
     * @param id      el ID del producto a actualizar
     * @param request la solicitud con los nuevos datos
     * @return 200 con el producto actualizado, 404 si no existe
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProductoResponse> actualizar(@PathVariable Long id,
                                                       @Valid @RequestBody ProductoRequest request) {
        return ResponseEntity.ok(service.actualizar(id, request));
    }

    /**
     * Busca productos con stock bajo
     * @param minimo
     * @return
     */
    @GetMapping("/stock-bajo")
    public List<ProductoResponse> stockBajo(
            @RequestParam(defaultValue = "5") int minimo) {
        return service.stockBajo(minimo);
    }

}
