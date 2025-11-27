# CRUD Blog Application

Aplicación CRUD sencilla de blog desarrollada con Spring Boot 4.0 y MySQL, dockerizada con Docker Compose.

## 📋 Descripción

Esta aplicación permite a los usuarios:
- Crear posts de blog con título, contenido y autor
- Leer todos los posts (ordenados por fecha de creación, más recientes primero)
- Actualizar posts existentes
- Eliminar posts
- Buscar posts por autor o título

La fecha de creación y actualización se establece automáticamente.

## 🏗️ Arquitectura

La aplicación sigue una arquitectura en capas basada en los principios SOLID:

```
├── presentation/       # Controladores REST
├── application/        # Servicios, DTOs y Mappers
├── domain/            # Entidades de dominio
└── infrastructure/    # Repositorios y configuración
```

### Principios SOLID Aplicados

1. **Single Responsibility**: Cada clase tiene una única responsabilidad
    - Controladores: Solo manejan peticiones HTTP
    - Servicios: Solo contienen lógica de negocio
    - Repositorios: Solo manejan persistencia
    - Mappers: Solo convierten entre DTOs y entidades

2. **Open/Closed**: Abierto para extensión, cerrado para modificación
    - Uso de interfaces para servicios
    - Inyección de dependencias

3. **Liskov Substitution**: Las implementaciones son intercambiables
    - `BlogPostServiceImpl` implementa `BlogPostService`

4. **Interface Segregation**: Interfaces específicas y cohesivas
    - Interfaces pequeñas y enfocadas

5. **Dependency Inversion**: Dependencia de abstracciones
    - Los controladores dependen de interfaces de servicios
    - Los servicios dependen de interfaces de repositorios

### Antipatrones Evitados

- ❌ **God Object**: Clases separadas con responsabilidades específicas
- ❌ **Magic Numbers**: Constantes y validaciones con mensajes claros
- ❌ **Code Duplication**: Métodos helper reutilizables
- ❌ **Tight Coupling**: Uso de inyección de dependencias
- ❌ **Hardcoded Values**: Configuración externalizada en properties

## 🛠️ Tecnologías

- Java 17
- Spring Boot 4.0
- Spring Data JPA
- MySQL 8.0
- Docker & Docker Compose
- Lombok
- Maven

## 📁 Estructura del Proyecto

```
src/
└── main/
    ├── java/org/example/crud_blog/
    │   ├── application/
    │   │   ├── dto/
    │   │   │   ├── BlogPostDTO.java
    │   │   │   ├── CreateBlogPostRequest.java
    │   │   │   └── UpdateBlogPostRequest.java
    │   │   ├── mapper/
    │   │   │   └── BlogPostMapper.java
    │   │   └── service/
    │   │       ├── BlogPostService.java
    │   │       └── impl/
    │   │           └── BlogPostServiceImpl.java
    │   ├── domain/
    │   │   └── entity/
    │   │       └── BlogPost.java
    │   ├── infrastructure/
    │   │   ├── exception/
    │   │   │   ├── ErrorResponse.java
    │   │   │   ├── GlobalExceptionHandler.java
    │   │   │   └── ResourceNotFoundException.java
    │   │   └── repository/
    │   │       └── BlogPostRepository.java
    │   ├── presentation/
    │   │   └── controller/
    │   │       └── BlogPostController.java
    │   └── CrudBlogApplication.java
    └── resources/
        └── application.properties
```

## 🚀 Instalación y Ejecución

### Requisitos Previos

- Docker y Docker Compose instalados
- Puerto 8080 y 3306 disponibles

### Opción 1: Con Docker Compose (Recomendado)

1. Clonar el repositorio
2. En la raíz del proyecto, ejecutar:

```bash
docker-compose up --build
```

Esto iniciará:
- MySQL en el puerto 3306
- La aplicación Spring Boot en el puerto 8080

### Opción 2: Ejecución Local

1. Asegurarse de tener MySQL ejecutándose localmente
2. Configurar las credenciales en `application.properties`
3. Ejecutar:

```bash
./mvnw spring-boot:run
```

## 📚 API Endpoints

### Base URL
```
http://localhost:8080/api/posts
```

### Endpoints Disponibles

#### 1. Crear Post
```http
POST /api/posts
Content-Type: application/json

{
  "title": "Mi Primer Post",
  "content": "Este es el contenido de mi primer post",
  "author": "Juan Pérez"
}
```

**Respuesta (201 Created):**
```json
{
  "id": 1,
  "title": "Mi Primer Post",
  "content": "Este es el contenido de mi primer post",
  "author": "Juan Pérez",
  "createdAt": "2024-11-27 10:30:00",
  "updatedAt": "2024-11-27 10:30:00"
}
```

#### 2. Obtener Todos los Posts
```http
GET /api/posts
```

**Respuesta (200 OK):**
```json
[
  {
    "id": 1,
    "title": "Mi Primer Post",
    "content": "Contenido...",
    "author": "Juan Pérez",
    "createdAt": "2024-11-27 10:30:00",
    "updatedAt": "2024-11-27 10:30:00"
  }
]
```

#### 3. Obtener Post por ID
```http
GET /api/posts/{id}
```

#### 4. Actualizar Post
```http
PUT /api/posts/{id}
Content-Type: application/json

{
  "title": "Título Actualizado",
  "content": "Contenido actualizado",
  "author": "Juan Pérez"
}
```

#### 5. Eliminar Post
```http
DELETE /api/posts/{id}
```

**Respuesta (204 No Content)**

#### 6. Buscar por Autor
```http
GET /api/posts/search/author?author=Juan
```

#### 7. Buscar por Título
```http
GET /api/posts/search/title?title=Primer
```

## 🗄️ Esquema de Base de Datos

La tabla `blog_posts` se crea automáticamente con JPA:

```sql
CREATE TABLE blog_posts (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    content TEXT NOT NULL,
    author VARCHAR(100) NOT NULL,
    created_at DATETIME NOT NULL,
    updated_at DATETIME
);
```

## ✅ Validaciones

- **Título**: Obligatorio, máximo 200 caracteres
- **Contenido**: Obligatorio
- **Autor**: Obligatorio, máximo 100 caracteres
- **Fechas**: Establecidas automáticamente

## 🧪 Testing con Postman/cURL

### Ejemplo con cURL:

```bash
# Crear post
curl -X POST http://localhost:8080/api/posts \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Test Post",
    "content": "Contenido de prueba",
    "author": "Test Author"
  }'

# Obtener todos los posts
curl http://localhost:8080/api/posts

# Obtener post por ID
curl http://localhost:8080/api/posts/1

# Actualizar post
curl -X PUT http://localhost:8080/api/posts/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Título Actualizado",
    "content": "Contenido actualizado",
    "author": "Autor Actualizado"
  }'

# Eliminar post
curl -X DELETE http://localhost:8080/api/posts/1

# Buscar por autor
curl "http://localhost:8080/api/posts/search/author?author=Test"
```

## 📊 Calidad de Código

### SonarQube

El código sigue las mejores prácticas para obtener un reporte limpio en SonarQube:

- ✅ Sin code smells críticos
- ✅ Cobertura de código con logs
- ✅ Sin duplicación de código
- ✅ Manejo apropiado de excepciones
- ✅ Documentación completa con Javadoc
- ✅ Cumplimiento de principios SOLID

### Ejecutar Análisis de SonarQube

```bash
./mvnw clean verify sonar:sonar \
  -Dsonar.host.url=http://localhost:9000 \
  -Dsonar.login=your-token
```

## 🔧 Configuración

### Variables de Entorno en Docker

El archivo `docker-compose.yml` puede configurarse con:

```yaml
environment:
  SPRING_DATASOURCE_URL: jdbc:mysql://mysql:3306/blog_db
  SPRING_DATASOURCE_USERNAME: root
  SPRING_DATASOURCE_PASSWORD: root
```

### application.properties

Para ejecución local, modificar:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/blog_db
spring.datasource.username=root
spring.datasource.password=root
```

## 🐛 Troubleshooting

### Puerto ya en uso
```bash
# Verificar qué está usando el puerto
lsof -i :8080
lsof -i :3306

# Detener contenedores
docker-compose down
```

### Logs de la aplicación
```bash
# Ver logs del contenedor
docker logs blog_spring_app

# Ver logs en tiempo real
docker logs -f blog_spring_app
```

### Reiniciar contenedores
```bash
docker-compose down
docker-compose up --build
```

## 📝 Licencia

Proyecto educativo para laboratorio.

## 👥 Autor

Lab Student - 2024