# Prompt usado en el taller del curso de Java Backend en Tecsup

# SESIÓN 1

## Prompt 1 - Tomar las consideraciones del archivo PROYECTO.md
```
Lee el archivo PROYECTO.md donde se definen la caracteristica del proyecto, esta información se debe usar en todas las conversaciones futuras de este
proyecto. Despueés de leer el archivo, hazme un resumen de las "Reglas de trabajo"
```

## Prompt 2 - Implementar un endpoint PUT /api/productos/{id}
```
Implementar el endpoint PUT /api/productos/{id} para actualizar un producto. Debe recibir un                                                                                         
ProductoRequest validado con @Valid, responder 404 si el id no existe y devolver 200 con el ProductoResponse actualizado. Indicame los pasos a seguir y los codigos que debo         
agregar. Recuerda no hacer ningun cambio en el proyecto sin mi autorizacion  
```

# SESIÓN 2

## Prompt 3 - Actualización con la base de datos
```
Vuelve a leer el archivo PROYECTO.md donde se definen la caracteristica del proyecto, esta información se debe usar en todas las conversaciones futuras de este
proyecto. Despueés de leer el archivo, hazme un resumen de las "la base de datos"
```
## Prompt 4 - Creación de nuevo endpoint para pedidos
```
Lee el archivo de migracion V3__pedidos.sql, crea las entidades JPA : Cliente, Pedido y Detalle Pedido  y sus respectivos JPA Repositorios.
Cada Pedido tienes una lista de DetallePedido con mappedBy, cascade ALL y orphanRemoval, y un metodo agregarDetall que mantenga sincronizado el Pedido con el DetallePedido.
Muestra los cambios a realizar. NO HACER NINGUN CAMBIO  
```

```
Procede con los cambios y no modifiques ninguna migración.

```


```
Implementar el endpoint POST /api/pedidos. La petición de creación de un pedido es :
```
{
  "clienteId": 1,
  "items": [
    { "productoId": 1, "cantidad": 2 },
    { "productoId": 5, "cantidad": 1 }
  ]
}
```
Donde clienteId es el id del cliente. Cada item tiene el productoId y la cantidad. 
El endpoint debe crear un pedido con sus detalles, validar que el cliente y los productos existan, 
y devolver el pedido creado con su id y fecha de creacion. 
Indica los pasos a seguir y los codigos que debo agregar. 
Recuerda no hacer ningun cambio en el proyecto sin mi autorizacion

```


```
Procede con los cambios sugeridos
```

# SESIÓN 3

## Prompt 5 - Actualización con gestion de errores, documentaciones y perfiles
```
Vuelve a leer el archivo PROYECTO.md donde se definen la caracteristica del proyecto, esta información se debe usar en todas las conversaciones futuras de este
proyecto. Despueés de leer el archivo, hazme un resumen de las "los errores", "documentación" y "perfiles"
```

## Prompt 6 - Refactorización de la gestión de errores
```
- Se desea usar la exception RecursoNoEncontradoException si el producto o pedido no existe, y ClienteNoEncontradoException si el cliente no existe.
Refactoriza el código para que los controladores no capturen excepciones y se usen
- Se desea usar ReglaNegocioException cuando no exista el stock suficente para un producto en el pedido. 
Refactoriza el código para que los controladores no capturen excepciones y se usen
- Muestra los cambios a realizar. NO HACER NINGUN CAMBIO  

```


## Prompt 7 - Evaluar el uso de ResponseStatusException
```
Busca en todo el proyecto los usos de ResponseStatusException.
```

# Semana ;04

## Prompt 8

```
  Agregar a ProductoServiceTest la prueba stockBajoObtenerProductos. Configure el repositorio para que
  buscarConStockBajo(5) devuelva una lista con dos productos y compruebe que el servicio devuelve dos elementos.  
  Tome como modelo la prueba buscarProductoQueExiste. Considerar que el servicio convierte cada producto con el mapper, 
  así que también debe configurar mapper.toResponse(...) para cada uno. 
  No hacer ningun cambio en el codigo, solo muestrate los fragmentos de codigo a cambiar.

```
## Prompt 9 - Actualización con pruebas
```
Vuelve a leer el archivo PROYECTO.md donde se definen la caracteristica del proyecto, esta información se debe usar en todas las conversaciones futuras de este
proyecto. Despueés de leer el archivo, hazme un resumen de "Pruebas de Software"
```

## Prompt 10 - Uniformar librerias para pruebas con AssertJ
```
Revisa que en todas las clases de pruebas se este usando AssertJ. En caso haya clases que no lo esten usando, dame una propuesta para migrarlas, solo si fuera necesario. No hagas cambios en el codigo fuente.
```