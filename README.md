# Gimnasio

Aplicación de escritorio Java Swing para gestionar clientes, matrículas y pagos de un gimnasio.

## Requisitos

- JDK 21
- Apache Ant
- MySQL

Las dependencias JDBC de MySQL y AbsoluteLayout están incluidas en `lib/`.

## Configuración de la base de datos

La aplicación necesita que MySQL esté ejecutándose. Antes de iniciarla, configura estas variables de entorno:

| Variable | Obligatoria | Valor predeterminado |
| --- | --- | --- |
| `MYSQL_USER` | Sí | — |
| `MYSQL_PASSWORD` | Sí | — |
| `MYSQL_HOST` | No | `localhost` |
| `MYSQL_PORT` | No | `3306` |
| `MYSQL_DATABASE` | No | `gimnasio_db` |

El usuario de MySQL debe poder crear la base de datos y las tablas. La aplicación inicializa el esquema al arrancar. También puedes usar los scripts de `database/` para crear o actualizar el esquema manualmente.

En PowerShell, configura las credenciales para la sesión actual (sustituye los marcadores por los valores de tu entorno):

```powershell
$env:MYSQL_USER = Read-Host "Usuario de MySQL"
$securePassword = Read-Host "Contraseña de MySQL" -AsSecureString
$env:MYSQL_PASSWORD = [System.Net.NetworkCredential]::new("", $securePassword).Password
```

## Ejecutar

Desde la carpeta del proyecto, ejecuta:

```powershell
ant run
```

Los archivos compilados y empaquetados se generan en `build/` y `dist/`; no se incluyen en el repositorio.
