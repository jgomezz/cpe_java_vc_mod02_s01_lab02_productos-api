package pe.edu.tecsup.productosapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/operaciones")
public class OperacionesController {

    @GetMapping("/sumar/{nro1}/{nro2}")
    public int sumar(@PathVariable int nro1, @PathVariable int nro2) {

        return nro1 + nro2 ;
    }
}
