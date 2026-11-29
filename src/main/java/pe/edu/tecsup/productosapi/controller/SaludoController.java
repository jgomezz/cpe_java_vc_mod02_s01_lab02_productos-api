package pe.edu.tecsup.productosapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class SaludoController {


    @GetMapping("/saludo/{nombre}")
    public Map<String, String> saludar(@PathVariable String nombre) {
        return Map.of("saludo", "Hola, " + nombre);
    }

    @GetMapping("/saludo2/{nombre}")
    public String saludar2(@PathVariable String nombre) {
        return "Hola, " + nombre;
    }


}
