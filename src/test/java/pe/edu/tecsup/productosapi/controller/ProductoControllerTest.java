package pe.edu.tecsup.productosapi.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import pe.edu.tecsup.productosapi.dto.ProductoResponse;
import pe.edu.tecsup.productosapi.service.ProductoService;

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProductoController.class)
class ProductoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProductoService service;

    @Test
    void buscarProductoQueExiste() throws Exception {

        when(service.buscar(1L)).thenReturn(new ProductoResponse(
                1L, "Mouse", new BigDecimal("59.90"), 10, "Accesorios"));

        mockMvc.perform(get("/api/productos/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Mouse"))
                .andExpect(jsonPath("$.categoria").value("Accesorios"));


    }

    @Test
    void crearProductoValido() throws Exception {
        String json = """
                { "nombre": "Mouse inalámbrico", 
                  "precio": 59.90,
                  "stock": 10, 
                   "categoriaId": 2 }
                """;
        when(service.crear(any())).thenReturn(new ProductoResponse(
                15L, "Mouse inalámbrico", new BigDecimal("59.90"), 10, "Accesorios"));

        mockMvc.perform(post("/api/productos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(15));
    }


}