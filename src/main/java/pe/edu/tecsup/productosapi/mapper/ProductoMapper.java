package pe.edu.tecsup.productosapi.mapper;


import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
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
    @Mapping(target = "categoria", ignore = true)
    Producto toEntity(ProductoRequest request);

    /**
     * Convierte un objeto Producto a ProductoResponse
     *
     * @param producto el objeto Producto a convertir
     * @return el objeto ProductoResponse resultante
     */
    @Mapping(target = "categoria", source = "categoria.nombre")
    ProductoResponse toResponse(Producto producto);

    /**
     * Copia los datos de ProductoRequest sobre un Producto existente
     *
     * @param request  los nuevos datos
     * @param producto la entidad a actualizar
     */
    @Mapping(target = "id", ignore = true)
    void updateEntity(ProductoRequest request, @MappingTarget Producto producto);

}
