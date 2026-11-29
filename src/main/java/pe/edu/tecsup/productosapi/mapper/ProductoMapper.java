package pe.edu.tecsup.productosapi.mapper;


import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pe.edu.tecsup.productosapi.dto.ProductoRequest;
import pe.edu.tecsup.productosapi.dto.ProductoResponse;
import pe.edu.tecsup.productosapi.model.Producto;

@Mapper(componentModel = "spring")
public interface ProductoMapper {

    /**
     *
     * Convierte un objeto ProductoRequest a Producto
     * @param request
     * @return
     */
    @Mapping(target = "id", ignore = true)
    Producto toEntity(ProductoRequest request);

    /**
     * Convierte un objeto Producto a ProductoResponse
     *
     * @param producto el objeto Producto a convertir
     * @return el objeto ProductoResponse resultante
     */
    ProductoResponse toResponse(Producto producto);

}
