package pe.edu.tecsup.productosapi.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI informacionApi() {
        return new OpenAPI().info(new Info()
                .title("API de productos y pedidos")
                .version("1.0")
                .description("Catálogo de productos, clientes y pedidos."));
    }
}
