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