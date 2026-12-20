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
- las trazas de la aplicacion se deben realizar con @Slf4j.
- La configuración está en application.yaml.
- @Transactional en el servicio; readOnly = true en las consultas.
- Evitar consultas N+1 con @EntityGraph o join fetch.

## Reglas de trabajo
- Antes de modificar archivos, explicar los cambios y esperar confirmación.
- Después de cada cambio, compilar con ./mvnw compile.

## Errores
- Los servicios lanzan RecursoNoEncontradoException (404), ClienteNoEncontradoException (404) o
  ReglaNegocioException (409). No usar ResponseStatusException.
- GlobalExceptionHandler convierte las excepciones en ProblemDetail.
- Los controladores no capturan excepciones.

## Documentación
- Solo activar Swagger en el perfil dev. En prod, desactivarlo.
- Solo activar OpenAPI en el perfil dev. En prod, desactivarlo.

## Perfiles
- Se usan perfiles dev y prod. El perfil dev es el predeterminado.
- Cada perfil tiene su propia configuración en application-dev.yaml y application-prod.yaml.
- La configuración de la base de datos se encuentra en application.yaml 
- La definicion del perfil por defecto se encuentra en application.yaml

## Pruebas de Software
- El proyecto usa Spring Boot 4: @MockitoBean (no @MockBean) y @WebMvcTest del paquete org.springframework.boot.webmvc.test.autoconfigure.
- Servicios: JUnit 5 y Mockito con @ExtendWith(MockitoExtension.class), sin levantar Spring.
- Controladores: @WebMvcTest con MockMvc y el servicio simulado.
- Aserciones con AssertJ. Cada prueba tiene al menos una aserción sobre un valor concreto; los valores esperados se escriben a mano.
- La cobertura de las pruebas se realizar con JaCoCo
