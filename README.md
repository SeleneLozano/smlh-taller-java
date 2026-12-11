# Módulo 7 · Construcción de API REST con JAX-RS (Jersey) — solución

## Qué hay aquí

Esta carpeta muestra **cómo debe quedar tu proyecto `trabajo/cuentas-api/` al cerrar el módulo 7**. No se entrega al inicio: el instructor la comparte al cierre del módulo si hace falta, para que compares tu resultado o te pongas al día.

Es la solución del módulo 6, más el material base de `ejercicios/M07-api-rest/`, más el incremento del módulo 7.

| Archivo | Estado |
|---|---|
| `src/main/java/mx/taller/cuentas/dto/CuentaRequestDto.java` | Material base (sin cambios) |
| `src/main/java/mx/taller/cuentas/dto/OperacionRequestDto.java` | Material base (sin cambios; para la extensión de abonos y cargos) |
| `src/main/java/mx/taller/cuentas/dto/ErrorDto.java` | Material base (sin cambios; incluye `codigoDe(ex)`) |
| `src/main/java/mx/taller/cuentas/config/JerseyConfig.java` | **Nuevo** (demo): `ResourceConfig` como `@Bean`, con tres `register(...)` |
| `src/main/java/mx/taller/cuentas/resource/CuentaResource.java` | **Nuevo**: los cinco endpoints |
| `src/main/java/mx/taller/cuentas/exception/mapper/RecursoNoEncontradoExceptionMapper.java` | **Nuevo** (guiada): 404 |
| `src/main/java/mx/taller/cuentas/exception/mapper/ReglaNegocioExceptionMapper.java` | **Nuevo** (guiada): 400 o 409 |
| `postman/cuentas-api.postman_collection.json` | Llega con solo la variable `baseUrl`; **12 peticiones** exportadas de Postman |
| Todo lo demás (servicio, repositorio, `Cuenta`, pruebas, `application.properties`…) | Igual que en el módulo 6 |

## Qué se resolvió

| Momento | Endpoint | Éxito | Errores |
|---|---|---|---|
| Demo | `GET /cuentas` (`listar`) | 200 y un arreglo | — |
| Guiada | `GET /cuentas/{id}` (`consultar`) | 200 | 404 |
| Guiada | `POST /cuentas` (`abrir`) | 201 + `Location` | 400 |
| Reto | `PUT /cuentas/{id}` (`actualizarTitular`) | 200 | 400, 404 |
| Reto | `DELETE /cuentas/{id}` (`cerrar`) | 204 | 404, 409 |

Detalles que conviene revisar contra tu proyecto:

- **`JerseyConfig` registra tres clases:** `CuentaResource` y los dos mappers. Sin la línea del recurso, `GET /cuentas` responde 404 en HTML. Sin `ReglaNegocioExceptionMapper`, un titular vacío responde 500 en HTML. Sin `RecursoNoEncontradoExceptionMapper`, una cuenta inexistente responde **409** `CUENTA_NO_ENCONTRADA`, porque la atrapa el mapper del padre.
- **El recurso no tiene reglas:** recibe la interfaz `CuentaService` por constructor y traduce. Las reglas (R1, R5, R6) siguen en `Cuenta` y en el servicio.
- **`Location`** se arma con `URI.create("/cuentas/" + id)`; Jersey la vuelve absoluta: `http://localhost:8081/cuentas/1`.
- **`ReglaNegocioExceptionMapper`** responde 400 si la excepción es un `DatoInvalidoException` (o una hija, como `MontoInvalidoException`) y 409 en cualquier otro caso. El código del `ErrorDto` sale de `ErrorDto.codigoDe(ex)`.
- **No hay pruebas nuevas:** la API se prueba a mano con Postman. La prueba unitaria del recurso llega en el módulo 10.

## Cómo comprobarlo

```bash
mvn test
```

**Debes ver:** `Tests run: 33, Failures: 0, Errors: 0, Skipped: 0` y `BUILD SUCCESS` (las mismas del módulo 6).

```bash
mvn spring-boot:run
```

**Debes ver:** `Tomcat started on port 8081`, `cuentas-api iniciada` y `Número de cuenta de ejemplo: 1000000000`.

Con la app recién arrancada, importa `postman/cuentas-api.postman_collection.json` en Postman y envía las 12 peticiones **en orden**. Cada una dice en su descripción lo que debe responder:

| Petición | Código |
|---|---|
| 01 Listar cuentas | 200 `[]` |
| 02 Abrir cuenta con saldo | 201, `Location: http://localhost:8081/cuentas/1` |
| 03 Abrir cuenta sin saldo | 201, `Location: http://localhost:8081/cuentas/2` |
| 04 Abrir con titular vacío | 400 `DATO_INVALIDO` |
| 05 Consultar cuenta 1 | 200 |
| 06 Consultar cuenta inexistente | 404 `NO_ENCONTRADO` |
| 07 Actualizar titular | 200, titular `Ana María López` |
| 08 Actualizar con titular vacío | 400 `DATO_INVALIDO` |
| 09 Actualizar cuenta inexistente | 404 `NO_ENCONTRADO` |
| 10 Cerrar cuenta con saldo | 409 `CUENTA_CON_SALDO` |
| 11 Cerrar cuenta sin saldo | 204, sin cuerpo |
| 12 Cerrar cuenta inexistente | 404 `NO_ENCONTRADO` |

Detén la app con Ctrl+C. Si vuelves a enviar la colección, reinicia antes: los ids viven en memoria.

## Historial esperado

Un commit por endpoint, en cada computadora:

```text
Material base del M07
GET /cuentas: listar
GET /cuentas/{id} con 404
POST /cuentas con 201 y 400
PUT /cuentas/{id} con 400 y 404
DELETE /cuentas/{id} con 404 y 409
Colección Postman del M07
```

## Si te atrasaste

1. Copia esta carpeta completa como `taller-java/trabajo/cuentas-api/` (sin `target/`).
2. Comprueba con `mvn test` y con la colección en Postman.
3. Haz un commit "Agrega cuentas-api del módulo 7" y el tag `m07`.
