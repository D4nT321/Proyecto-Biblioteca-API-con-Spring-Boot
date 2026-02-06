# 📚 Biblioteca API - Spring Boot

API REST desarrollada con **Spring Boot** para la gestión de libros de una biblioteca.
Permite crear, consultar, actualizar, eliminar y buscar libros, aplicando buenas prácticas
de arquitectura en capas, validaciones y documentación con Swagger (OpenAPI).

---

## 🚀 Tecnologías utilizadas

- Java 21
- Spring Boot 3.5.10
- Spring Web (REST)
- Spring Validation
- SpringDoc OpenAPI (Swagger)
- Maven
- Tomcat embebido

---

## 🧱 Arquitectura del proyecto

El proyecto sigue una **arquitectura en capas**:

```text
controller  → recibe las peticiones HTTP
service     → contiene la lógica de negocio
repository  → acceso a datos
model       → entidades del sistema
exception   → manejo de errores personalizados

Método	Endpoint	Descripción
GET	/api/libros	Obtener todos los libros
GET	/api/libros/{id}	Obtener libro por ID
POST	/api/libros	Crear un nuevo libro
PUT	/api/libros/{id}	Actualizar un libro
DELETE	/api/libros/{id}	Eliminar un libro
GET	/api/libros/buscar?q=texto	Buscar por título o autor

Ejemplo JSON para crear un libro
{
  "titulo": "Cien años de soledad",
  "autor": "Gabriel García Márquez",
  "isbn": "9788439720723",
  "anioPublicacion": 1967,
  "genero": "Novela"
}

Manejo de errores

400 → Validaciones incorrectas

404 → Recurso no encontrado

500 → Error interno del servidor

Todos los errores están centralizados mediante un manejador global de excepciones.

👨‍💻 Autor

Proyecto desarrollado como práctica académica con enfoque en buenas prácticas
de desarrollo backend con Spring Boot.

# Documentación Técnica – Biblioteca API

## Descripción
API REST para la gestión de libros en una biblioteca. Implementa arquitectura en capas
y expone endpoints documentados con Swagger.

## Capas del sistema

### Controller
Responsable de:
- Recibir peticiones HTTP
- Validar datos de entrada
- Retornar respuestas HTTP

### Service
Contiene:
- Lógica de negocio
- Validaciones funcionales
- Reglas del sistema

### Repository
Encargado de:
- Acceso a datos
- Operaciones CRUD

### Model
Define:
- Estructura de datos
- Validaciones
- Esquemas Swagger

## Manejo de errores
Se utilizan excepciones personalizadas para:
- Recursos no encontrados (404)
- Errores de validación (400)

## Documentación OpenAPI
Swagger disponible en:
http://localhost:8081/swagger-ui.html

server.port=8081
spring.application.name=biblioteca-api