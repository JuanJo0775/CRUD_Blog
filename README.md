# 📝 Blog CRUD Application

Aplicación CRUD completa de Blog desarrollada con Spring Boot 3.4.1, MySQL 8.0 y Docker. Incluye una interfaz web moderna y elegante para crear, leer, actualizar y eliminar posts de blog.

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.4.1-brightgreen)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue)
![Docker](https://img.shields.io/badge/Docker-Compose-blue)

## ✨ Características

- ✅ **CRUD Completo**: Crear, leer, actualizar y eliminar posts
- ✅ **Interfaz Web Moderna**: UI elegante y responsiva con gradientes y animaciones
- ✅ **API REST**: Endpoints documentados y fáciles de usar
- ✅ **Base de Datos MySQL**: Con datos de ejemplo incluidos
- ✅ **Dockerizado**: Todo corre en contenedores (aplicación + base de datos)
- ✅ **Arquitectura Limpia**: DDD con principios SOLID
- ✅ **Validaciones**: Validación de datos con Bean Validation
- ✅ **Manejo de Errores**: Gestión centralizada de excepciones
- ✅ **Código Documentado**: Javadoc completo y comentarios útiles
- ✅ **Listo para SonarQube**: Cumple con las mejores prácticas

## 🏗️ Arquitectura

```
presentation/       → Controllers (API REST)
application/        → Services, DTOs, Mappers
domain/            → Entities (Modelo de dominio)
infrastructure/    → Repositories, Exceptions
```

**Principios aplicados:** SOLID, DDD, Clean Architecture, Separation of Concerns

## 🚀 Inicio Rápido

### Prerrequisitos

- Docker Desktop instalado
- Docker Compose
- Puerto 8080 y 3306 disponibles

### Instalación

1. **Clonar el repositorio**
```bash
git clone <repository-url>
cd CRUD_Blog
```

2. **Crear directorio para scripts SQL**
```bash
mkdir -p init-db
```

3. **Asegurarse de que todos los archivos estén en su lugar**
```
init-db/01-init.sql
src/main/resources/static/index.html
src/main/resources/application.properties
docker-compose.yml
Dockerfile
```

4. **Iniciar los contenedores**
```bash
docker-compose up -d --build
```

5. **Esperar a que la aplicación esté lista** (2-3 minutos)
```bash
docker-compose logs -f blog_app
# Buscar: "Started CrudBlogApplication"
```

6. **Acceder a la aplicación**
- **Interfaz Web**: http://localhost:8080
- **API REST**: http://localhost:8080/api/posts

## 🌐 Interfaz Web

### Características de la UI

- 🎨 **Diseño Moderno**: Gradientes suaves y tarjetas con sombras
- 📱 **Responsivo**: Se adapta a móviles, tablets y escritorio
- ✨ **Animaciones**: Efectos hover y transiciones suaves
- 🔄 **Tiempo Real**: Actualización inmediata de la lista de posts
- ✏️ **Modal de Edición**: Interfaz elegante para editar posts
- 🗑️ **Confirmación de Eliminación**: Previene eliminaciones accidentales
- 📅 **Timestamps Automáticos**: Fechas formateadas automáticamente
- 🎯 **Validación de Formularios**: Validación en cliente y servidor

### Uso de la Interfaz

1. **Crear un Post**:
    - Completa el formulario con título, autor y contenido
    - Haz clic en "Publicar Post"
    - El post aparece inmediatamente en la lista

2. **Editar un Post**:
    - Haz clic en el botón "✏️ Editar"
    - Se abre un modal con los datos del post
    - Modifica los campos necesarios
    - Haz clic en "Guardar Cambios"

3. **Eliminar un Post**:
    - Haz clic en el botón "🗑️ Eliminar"
    - Confirma la eliminación
    - El post desaparece de la lista

## 📡 API REST

### Endpoints Disponibles

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| `GET` | `/api/posts` | Obtener todos los posts |
| `GET` | `/api/posts/{id}` | Obtener un post por ID |
| `POST` | `/api/posts` | Crear un nuevo post |
| `PUT` | `/api/posts/{id}` | Actualizar un post |
| `DELETE` | `/api/posts/{id}` | Eliminar un post |
| `GET` | `/api/posts/search/author?author={name}` | Buscar por autor |
| `GET` | `/api/posts/search/title?title={text}` | Buscar por título |

### Ejemplos de Uso

#### Crear un Post
```bash
curl -X POST http://localhost:8080/api/posts \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Mi Primer Post",
    "content": "Este es el contenido de mi primer post",
    "author": "Juan Pérez"
  }'
```

#### Obtener Todos los Posts
```bash
curl http://localhost:8080/api/posts
```

#### Actualizar un Post
```bash
curl -X PUT http://localhost:8080/api/posts/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Post Actualizado",
    "content": "Contenido actualizado",
    "author": "Juan Pérez"
  }'
```

#### Eliminar un Post
```bash
curl -X DELETE http://localhost:8080/api/posts/1
```

#### Buscar por Autor
```bash
curl "http://localhost:8080/api/posts/search/author?author=Juan"
```

## 🗄️ Base de Datos

### Estructura de la Tabla `blog_posts`

| Campo | Tipo | Descripción |
|-------|------|-------------|
| `id` | BIGINT | ID auto-incremental (PK) |
| `title` | VARCHAR(200) | Título del post |
| `content` | TEXT | Contenido del post |
| `author` | VARCHAR(100) | Autor del post |
| `created_at` | DATETIME | Fecha de creación |
| `updated_at` | DATETIME | Fecha de última actualización |

### Índices

- `idx_author`: Para búsquedas por autor
- `idx_created_at`: Para ordenamiento por fecha
- `idx_title`: Para búsquedas por título

### Datos de Ejemplo

La base de datos se inicializa con 3 posts de ejemplo:
1. Bienvenido a Mi Blog
2. Introducción a Spring Boot
3. Docker y Contenedores

## 🐳 Docker

### Arquitectura de Contenedores

```
┌──────────────────────────┐
│   blog_spring_app        │
│   Spring Boot 3.4.1      │
│   Puerto: 8080           │
└──────────┬───────────────┘
           │
           │ JDBC Connection
           ↓
┌──────────────────────────┐
│   blog_mysql             │
│   MySQL 8.0              │
│   Puerto: 3306           │
│   Volumen: mysql_data    │
└──────────────────────────┘
```

### Comandos Docker Útiles

```bash
# Ver estado de los contenedores
docker-compose ps

# Ver logs en tiempo real
docker-compose logs -f

# Reiniciar la aplicación
docker-compose restart blog_app

# Detener todo (mantiene datos)
docker-compose down

# Detener todo (elimina datos)
docker-compose down -v

# Acceder a MySQL
docker exec -it blog_mysql mysql -uroot -proot blog_db

# Ver posts en la BD
docker exec -it blog_mysql mysql -uroot -proot blog_db \
  -e "SELECT * FROM blog_posts;"
```

## 🧪 Testing

### Ejecutar Tests

```bash
# Con Maven
./mvnw test

# Con Docker (compilación completa)
docker-compose build
```

### Estructura de Tests

```
src/test/java/
└── org/example/crud_blog/
    └── CrudBlogApplicationTests.java
```

## 📊 Análisis con SonarQube

### Iniciar SonarQube

```bash
docker run -d --name sonarqube -p 9000:9000 sonarqube:latest
```

### Analizar el Proyecto

```bash
./mvnw clean verify sonar:sonar \
  -Dsonar.projectKey=blog-crud \
  -Dsonar.host.url=http://localhost:9000 \
  -Dsonar.login=<tu-token>
```

### Métricas Esperadas

- ✅ Calificación: A
- ✅ Cobertura: > 80%
- ✅ Code Smells: 0 críticos
- ✅ Deuda Técnica: < 1 día
- ✅ Complejidad Ciclomática: < 10

## 🔧 Configuración

### Archivo `application.properties`

```properties
# Servidor
server.port=8080

# Base de Datos
spring.datasource.url=jdbc:mysql://localhost:3306/blog_db
spring.datasource.username=root
spring.datasource.password=root

# JPA/Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

# Logging
logging.level.org.example.crud_blog=DEBUG
```

### Variables de Entorno en Docker

```yaml
environment:
  SPRING_DATASOURCE_URL: jdbc:mysql://mysql:3306/blog_db
  SPRING_DATASOURCE_USERNAME: root
  SPRING_DATASOURCE_PASSWORD: root
```

## 🛠️ Tecnologías Utilizadas

- **Backend**:
    - Java 17
    - Spring Boot 3.4.1
    - Spring Data JPA
    - Spring Web
    - Bean Validation

- **Base de Datos**:
    - MySQL 8.0
    - Flyway (opcional)

- **Frontend**:
    - HTML5
    - CSS3 (con animaciones y gradientes)
    - JavaScript Vanilla (ES6+)
    - Fetch API

- **DevOps**:
    - Docker
    - Docker Compose
    - Maven 3.9.11

- **Herramientas de Desarrollo**:
    - Lombok
    - SLF4J (Logging)
    - H2 Database (Testing)

## 📁 Estructura del Proyecto

```
CRUD_Blog/
├── src/
│   ├── main/
│   │   ├── java/org/example/crud_blog/
│   │   │   ├── CrudBlogApplication.java
│   │   │   ├── application/
│   │   │   │   ├── dto/
│   │   │   │   │   ├── BlogPostDTO.java
│   │   │   │   │   ├── CreateBlogPostRequest.java
│   │   │   │   │   └── UpdateBlogPostRequest.java
│   │   │   │   ├── mapper/
│   │   │   │   │   └── BlogPostMapper.java
│   │   │   │   └── service/
│   │   │   │       ├── BlogPostService.java
│   │   │   │       └── BlogPostServiceImpl.java
│   │   │   ├── domain/
│   │   │   │   └── entity/
│   │   │   │       └── BlogPost.java
│   │   │   ├── infrastructure/
│   │   │   │   ├── exception/
│   │   │   │   │   ├── ErrorResponse.java
│   │   │   │   │   ├── GlobalExceptionHandler.java
│   │   │   │   │   └── ResourceNotFoundException.java
│   │   │   │   └── repository/
│   │   │   │       └── BlogPostRepository.java
│   │   │   └── presentation/
│   │   │       └── controller/
│   │   │           └── BlogPostController.java
│   │   └── resources/
│   │       ├── static/
│   │       │   └── index.html
│   │       └── application.properties
│   └── test/
│       └── java/org/example/crud_blog/
│           └── CrudBlogApplicationTests.java
├── init-db/
│   └── 01-init.sql
├── docker-compose.yml
├── Dockerfile
├── pom.xml
├── README.md
├── DEPLOYMENT.md
└── ARQUITECTURA_Y_BUENAS_PRACTICAS.md
```

## 🔍 Solución de Problemas

### La aplicación no puede conectar a MySQL

```bash
# Verificar que MySQL está listo
docker-compose logs -f mysql

# Reiniciar la aplicación
docker-compose restart blog_app
```

### Puerto 8080 en uso

```bash
# Windows
netstat -ano | findstr :8080
taskkill /PID <PID> /F

# Linux/Mac
lsof -i :8080
kill -9 <PID>
```

### La interfaz web no carga

```bash
# Verificar que index.html existe en src/main/resources/static/
# Reconstruir la imagen
docker-compose down
docker-compose up -d --build
```

### Los cambios no se reflejan

```bash
# Reconstruir sin cache
docker-compose build --no-cache
docker-compose up -d
```

## 🏆 Buenas Prácticas Implementadas

- ✅ Arquitectura en capas (DDD)
- ✅ Principios SOLID
- ✅ Separación de responsabilidades
- ✅ DTOs para transferencia de datos
- ✅ Mappers para conversión de objetos
- ✅ Validación con Bean Validation
- ✅ Manejo centralizado de excepciones
- ✅ Logging estructurado con SLF4J
- ✅ Transacciones con Spring
- ✅ Queries optimizadas con JPA
- ✅ Documentación completa con Javadoc
- ✅ Configuración externalizada
- ✅ Contenedorización con Docker
- ✅ Prevención de XSS en frontend
- ✅ Índices en base de datos

## 📚 Documentación Adicional

- [DEPLOYMENT.md](DEPLOYMENT.md) - Guía detallada de despliegue
- [ARQUITECTURA_Y_BUENAS_PRACTICAS.md](ARQUITECTURA_Y_BUENAS_PRACTICAS.md) - Arquitectura y calidad del código
- Javadoc completo en el código fuente

## 👨‍💻 Desarrollo

### Ejecutar en modo desarrollo

```bash
# Sin Docker (requiere MySQL local)
./mvnw spring-boot:run

# Con hot reload (DevTools)
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

### Compilar el proyecto

```bash
# Compilar sin tests
./mvnw clean package -DskipTests

# Compilar con tests
./mvnw clean package

# Limpiar compilaciones anteriores
./mvnw clean
```

## 🤝 Contribuir

Este es un proyecto educativo para laboratorio. Siéntete libre de:
- Reportar issues
- Proponer mejoras
- Hacer fork del proyecto
- Enviar pull requests

## 📝 Licencia

Este proyecto es de código abierto para fines educativos.

## 👤 Autor

Juan Jose Naranjo Bocanegra - Laboratorio de Programación

---

## 🎉 ¡Listo para usar!

1. Sigue la [Guía de Despliegue](DEPLOYMENT.md)
2. Abre http://localhost:8080
3. ¡Comienza a crear posts!

**¿Preguntas?** Revisa la documentación o los logs: `docker-compose logs -f`