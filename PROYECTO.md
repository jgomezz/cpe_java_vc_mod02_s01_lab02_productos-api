# Nombre del proyecto : productos-api
Proyecto de API REST con Spring Boot 4.1, Java 21 y Maven.

## Arquitectura
- Usa una arquitectura de capas con paquetes: controller, service, repository, model, dto y mapper.
- Persistencia con Spring Data JPA y MySQL. Los repositorios son
  interfaces que extienden JpaRepository.
- El controlador solo llama al servicio; nunca al repositorio.
- Las respuestas usan los records ProductoRequest y ProductoResponse.

## Base de datos
- Se usará MySQL 8.0 como base de datos.
- Las tablas se crean solo con migraciones de Flyway, en la carpeta
  src/main/resources/db/migration.

## Convenciones
- @Getter y @Setter en la entidad; @RequiredArgsConstructor para las inyecciones por constructor.
- Relaciones @ManyToOne siempre con FetchType.LAZY.
- MapStruct para convertir entre la entidad y los DTO.
- Validaciones con Bean Validation y @Valid.
- Errores con ResponseStatusException.
- las trazas de la aplicacion se deben realizar con @Slf4j.
- La configuración está en application.yaml.
- @Transactional en el servicio; readOnly = true en las consultas.
- Evitar consultas N+1 con @EntityGraph o join fetch.


## Reglas de trabajo
- Antes de modificar archivos, explicar los cambios y esperar confirmación.
- Después de cada cambio, compilar con ./mvnw compile.