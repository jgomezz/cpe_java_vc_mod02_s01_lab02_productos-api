# Proceso de instalación de MySQL en Ubuntu 22.04


## Crear base de datos y usuario
```
CREATE DATABASE tiendavc CHARACTER SET utf8mb4;
CREATE USER 'tiendavc'@'localhost' IDENTIFIED BY 'tiendavc123';
GRANT ALL PRIVILEGES ON tiendavc.* TO 'tiendavc'@'localhost';
```