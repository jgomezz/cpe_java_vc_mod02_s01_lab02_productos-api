package pe.edu.tecsup.productosapi;


import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.client.match.ContentRequestMatchers;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.tecsup.productosapi.model.Producto;
import pe.edu.tecsup.productosapi.repository.ProductoRepository;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
public class ProductoIntegrationTest {

    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ProductoRepository productoRepository;

    @Test
    void crear_guardaElProductoEnLaBaseDeDatos() throws Exception {
        long totalInicial = productoRepository.count();
        String json = """
               {"nombre": "Auriculares Bluetooth", "precio": 129.90,
                "stock": 15, "categoriaId": 2}
               """;

        MvcResult resultado = mockMvc.perform(post("/api/productos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.categoria").value("Periféricos"))
                .andReturn();


        Integer idCreado = JsonPath.read(
                resultado.getResponse().getContentAsString(), "$.id");


        Producto guardado = productoRepository.findById(idCreado.longValue()).orElseThrow();

        assertThat(guardado.getNombre()).isEqualTo("Auriculares Bluetooth");
        assertThat(guardado.getStock()).isEqualTo(15);
        assertThat(productoRepository.count()).isEqualTo(totalInicial + 1);
    }

}
