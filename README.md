# 🧾 Sistema Backend - Facturación y Tareas

Backend con operaciones CRUD completas, validación de datos, patrón DTO y manejo global de excepciones.

## 🎯 Descripción
Sistema backend para la facturación y gestión de tareas. Permite crear facturas con múltiples detalles, calcular el total automáticamente, emitir facturas, y administrar una lista de tareas con prioridad y estado.

## 🛠 Stack tecnológico
| Capa | Tecnología |
|------|------------|
| Lenguaje | Java 21 |
| Framework | Spring Boot 4.0.0 |
| Web | Spring Web MVC |
| Persistencia | Spring Data JPA + PostgreSQL |
| Validación | Jakarta Bean Validation |
| Utilidades | Lombok |
| Build | Apache Maven |
| Control de versiones | Git / GitHub |

## 🏗 Arquitectura y patrones
Arquitectura en capas (`controller → service → repository → entity`) aplicando los siguientes patrones:

- **DTO (Data Transfer Object):** desacopla la capa de persistencia de la API, expidiendo solo los datos necesarios al cliente.
- **Bean Validation:** validación de datos de entrada (`@NotBlank`, `@Min`, `@DecimalMin`, `@Email`, `@Valid`, etc.).
- **Manejo global de excepciones:** `@RestControllerAdvice` que devuelve respuestas de error consistentes en lugar de trazas de pila.
- **Transacciones:** `@Transactional` para garantizar la integridad de los datos (factura + detalles).

## 📋 Endpoints

### Facturas
| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/facturas` | Listar todas las facturas |
| GET | `/api/facturas/{id}` | Obtener factura por ID (incluye detalles) |
| POST | `/api/facturas` | Crear factura con sus detalles |
| POST | `/api/facturas/{id}/emitir` | Emitir una factura en borrador |
| DELETE | `/api/facturas/{id}` | Eliminar factura |

### Tareas
| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/tareas` | Listar todas las tareas |
| GET | `/api/tareas/estado/{estado}` | Listar tareas por estado |
| GET | `/api/tareas/{id}` | Obtener tarea por ID |
| POST | `/api/tareas` | Crear tarea |
| PUT | `/api/tareas/{id}` | Actualizar tarea |
| DELETE | `/api/tareas/{id}` | Eliminar tarea |

## ▶️ Cómo ejecutar el proyecto

### Requisitos
- Java 21
- Apache Maven
- PostgreSQL

### Pasos
1. Clonar el repositorio:
   ```bash
   git clone <url-del-repositorio>
   cd facturacion-tareas
   ```
2. Crear la base de datos en PostgreSQL:
   ```sql
   CREATE DATABASE facturacion_tareas;
   ```
3. Configurar credenciales en `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/facturacion_tareas
   spring.datasource.username=postgres
   spring.datasource.password=tu_password
   ```
4. Ejecutar la aplicación:
   ```bash
   ./mvnw spring-boot:run
   ```
5. La API quedará disponible en: `http://localhost:8082`

## 🧪 Pruebas
Endpoints probados con **Postman**, cubriendo:
- CRUD completo de facturas y tareas.
- Validación de datos de entrada y mensajes de error claros.
- Cálculo automático del total de la factura desde sus detalles.
- Cambio de estado de factura (borrador → emitida).

## ✍️ Autor
Desarrollado como proyecto de portafolio para CV.