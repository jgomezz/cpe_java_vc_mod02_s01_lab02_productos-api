package pe.edu.tecsup.productosapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.web.config.EnableSpringDataWebSupport;

import static org.springframework.data.web.config.EnableSpringDataWebSupport.PageSerializationMode.VIA_DTO;

@SpringBootApplication
@EnableSpringDataWebSupport(pageSerializationMode = VIA_DTO)
public class CpeJavaVcMod02S01Lab02ProductosApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(CpeJavaVcMod02S01Lab02ProductosApiApplication.class, args);
    }

}
