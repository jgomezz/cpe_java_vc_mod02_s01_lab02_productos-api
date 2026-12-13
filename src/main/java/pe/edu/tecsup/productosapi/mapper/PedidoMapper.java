package pe.edu.tecsup.productosapi.mapper;

import pe.edu.tecsup.productosapi.dto.PedidoRequest;
import pe.edu.tecsup.productosapi.dto.PedidoResponse;
import pe.edu.tecsup.productosapi.model.Pedido;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PedidoMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fecha", ignore = true)
    @Mapping(target = "cliente", ignore = true)
    @Mapping(target = "total", ignore = true)
    @Mapping(target = "detalles", ignore = true)
    Pedido toEntity(PedidoRequest request);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "fecha", source = "fecha")
    PedidoResponse toResponse(Pedido entity);
}
