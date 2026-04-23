# Gamer's Heaven — Inventario de Videojuegos

Requisitos
- JDK 21
- Maven o usar el wrapper `./mvnw`
- (Opcional) Docker si prefieres ejecutar en contenedor

Arrancar con base de datos en memoria (H2) — modo por defecto (rápido para desarrollo y tests)

1. Ejecutar pruebas:

```bash
./mvnw test
```

2. Levantar la aplicación (H2 in-memory):

```bash
./mvnw spring-boot:run
```

La aplicación quedará disponible en http://127.0.0.1:8080

Usar Oracle (producción / integración)

1. Copia la plantilla del archivo de entorno y complétalo:

```bash
cp .env.example .env
# editar .env y rellenar DB_URL, DB_USER, DB_PASSWORD, TRUSTSTORE si aplica
```

2. Ejecuta el script de arranque para Oracle:

```bash
chmod +x run-oracle.sh
./run-oracle.sh
```

El script exporta las variables del `.env` y añade los parámetros JVM necesarios (trustStore si se provee).

Notas de seguridad
- No commitees `.env`. Está incluido en `.gitignore`.
- Para Oracle ATP con TCPS usa el Wallet/truststore y montar el archivo en una ruta segura.

Seed de datos
- `src/main/resources/data.sql` contiene datos iniciales que se cargan al arrancar (configurable por propiedades).


Endpoints principales
- GET /api/videogames
- GET /api/videogames/{id}
- GET /api/videogames/title/{title}
- GET /api/videogames/platform/{platform}
- POST /api/videogames
- PUT /api/videogames/{id}
- DELETE /api/videogames/{id}


