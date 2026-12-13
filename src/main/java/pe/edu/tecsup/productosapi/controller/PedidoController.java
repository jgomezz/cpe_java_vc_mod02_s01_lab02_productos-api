package pe.edu.tecsup.productosapi.controller;

import jakarta.validation.Valid;
import pe.edu.tecsup.productosapi.dto.PedidoRequest;
import pe.edu.tecsup.productosapi.dto.PedidoResponse;
import pe.edu.tecsup.productosapi.service.PedidoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidoService pedidoService;

    @PostMapping
    public ResponseEntity<PedidoResponse> crearPedido(@Valid @RequestBody PedidoRequest request) {
        PedidoResponse response = pedidoService.crearPedido(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
