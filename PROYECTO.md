# Nombre del proyecto : productos-api
Proyecto de API REST con Spring Boot 4.1, Java 21 y Maven.

## Arquitectura
- Usa una arquitectura de capas con paquetes: controller, service, repository, model, dto y mapper.
- El repositorio guarda los datos en memoria, con un Map.
- El controlador solo llama al servicio; nunca al repositorio.
- Las respuestas usan los records ProductoRequest y ProductoResponse.

## Convenciones
- Lombok: @Getter y @Setter en la entidad; @RequiredArgsConstructor para la
- Todas las inyecciones se hacen por constructor.
- MapStruct para convertir entre la entidad y los DTO.
- Validaciones con Bean Validation y @Valid.
- Errores con ResponseStatusException.
- las trazas de la aplicacion se deben realizar con @Slf4j.
- La configuración está en application.yaml.

## Reglas de trabajo
- Antes de modificar archivos, explicar los cambios y esperar confirmación.
- Después de cada cambio, compilar con ./mvnw compile.