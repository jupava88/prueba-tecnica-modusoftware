# API de empleados

Este proyecto permite consultar información de empleados por departamento o
por cargo y jefe.

La aplicación incluye el servicio y la base de datos en un mismo contenedor,
por lo que solo es necesario tener Docker instalado.

## Ejecutar el proyecto

Desde la carpeta del proyecto, construir la imagen:

```bash
docker build -t modusoftware-api .
```

Luego iniciar la aplicación:

```bash
docker run --rm --name modusoftware-api -p 8080:8080 modusoftware-api
```

Cuando el contenedor termine de iniciar, la API estará disponible en:

```text
http://localhost:8080
```

## Consultas disponibles

Consultar empleados de un departamento:

```bash
curl http://localhost:8080/employee/d001
```

Consultar empleados por cargo y jefe:

```bash
curl "http://localhost:8080/employee?title=DeveloperJP&managerId=1001"
```

## Colección de Postman

También puedes importar esta colección para probar el servicio:

```text
postman/Modusoftware.postman_collection.json
```

Para detener la aplicación:

```bash
docker stop modusoftware-api
```
