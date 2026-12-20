## Semana 01 - Ejercicio 01
- Crear un servicio rest para sumar 2 números, se enviaan de esta manera
    - http://localhost:8080/api/operaciones/sumar/4/3
      El resultado debe devolver 5


## Semana 02 - Ejercicio 02
- Crear un servicio rest que me permita obtener los productos que cuestan menos que 2000 soles, este valor es parametrizable, es decir, se debe enviar como parametro en la url, ejemplo 
    - http://localhost:8080/api/productos/menor/2000
      El resultado debe devolver todos los productos que cumplen con la condicion de precio menor a 2000 soles.:


## Semana 04 - 

- Agregue a ProductoServiceTest la prueba stockBajoObtenerProductos. Configure el repositorio para que 
  buscarConStockBajo(5) devuelva una lista con dos productos y compruebe que el servicio devuelve dos elementos.  
  Tome como modelo la prueba buscarProductoQueExiste.
   Nota: el servicio convierte cada producto con el mapper, así que también debe configurar mapper.toResponse(...) para cada uno.