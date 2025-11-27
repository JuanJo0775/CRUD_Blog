# 📝 Blog CRUD Application

Aplicación CRUD de Blog desarrollada con Spring Boot 4.0, MySQL 8.0 y Docker. Permite crear, leer, actualizar y eliminar posts de blog de manera sencilla.

## 🏗️ Arquitectura

La aplicación sigue una arquitectura en capas basada en **Domain-Driven Design (DDD)** y principios **SOLID**:

```
├── presentation/       # Capa de presentación (Controllers)
├── application/        # Capa de aplicación (Services, DTOs, Mappers)
├── domain/            # Capa de dominio (Entities)
└── infrastructure/    # Capa de infraestructura (Repositories, Exceptions)
```

### Principios SOLID Aplicados

- **Single Responsibility (SRP)**: Cada clase tiene una única responsabilidad
- **Open/Closed (OCP)**: Uso de interfaces para extensibilidad
- **Liskov Substitution (LSP)**: Implementaciones correctas de interfaces
- **Interface Segregation (ISP)**: Interfaces específicas y cohesivas
- **Dependency Inversion (DIP)**: Dependencia de abstracciones, no de implementaciones concretas

## 🚀 Tecnologías Utilizadas

- **Java 17**
- **Spring Boot 4.0.0**
- **Spring Data JPA**
- **MySQL 8.0**
- **Docker & Docker Compose**
- **Maven 3.9.11**
- **Lombok**
- **Jakarta Validation**

## 📋 Prerrequisitos

- Docker Desktop instalado
- Docker Compose
- Puerto 8080 y 3306 disponibles

## 🔧 Instalación y Ejecución

### Opción 1: Con Docker Compose (Recomendado)

1. **Clonar el repositorio**
```bash
git clone <repository-url>
cd CRUD_Blog
```

2. **Crear directorio para scripts SQL**
```bash
mkdir -p init-db
```

3. **Copiar el script de inicialización**
```bash
# Coloca el archivo 01-init.sql en la carpeta init-db/
```

4. **Iniciar los contenedores**
```bash
docker-compose up -d
```

5. **Verificar que los contenedores están corriendo**
```bash
docker-compose ps
```

6. **Ver logs de la aplicación**
```bash
docker-compose logs -f blog_app
```

7. **Acceder a la aplicación**
- API: http://localhost:8080/api/posts
- MySQL: localhost:3306 (usuario: root, password: root)

### Opción 2: Ejecución Local (sin Docker)

1. **Configurar MySQL local**
```sql
CREATE DATABASE blog_db;
```

2. **Compilar la aplicación**
```bash
./mvnw clean package -DskipTests
```

3. **Ejecutar la aplicación**
```bash
./mvnw spring-boot:run
```

## 📡 Endpoints de la API

### Crear Post
```bash
POST http://localhost:8080/api/posts
Content-Type: application/json

{
  "title": "Mi primer post",
  "content": "Este es el contenido de mi primer post",
  "author": "Juan Pérez"
}
```

### Obtener todos los Posts
```bash
GET http://localhost:8080/api/posts
```

### Obtener Post por ID
```bash
GET http://localhost:8080/api/posts/1
```

### Actualizar Post
```bash
PUT http://localhost:8080/api/posts/1
Content-Type: application/json

{
  "title": "Post actualizado",
  "content": "Contenido actualizado",
  "author": "Juan Pérez"
}
```

### Eliminar Post
```bash
DELETE http://localhost:8080/api/posts/1
```

### Buscar por Autor
```bash
GET http://localhost:8080/api/posts/search/author?author=Juan
```

### Buscar por Título
```bash
GET http://localhost:8080/api/posts/search/title?title=Docker
```

## 🧪 Pruebas con cURL

```bash
# Crear un post
curl -X POST http://localhost:8080/api/posts \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Introducción a Docker",
    "content": "Docker es una plataforma increíble para contenedores",
    "author": "María García"
  }'

# Obtener todos los posts
curl http://localhost:8080/api/posts

# Obtener un post específico
curl http://localhost:8080/api/posts/1

# Actualizar un post
curl -X PUT http://localhost:8080/api/posts/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Docker Actualizado",
    "content": "Contenido actualizado sobre Docker",
    "author": "María García"
  }'

# Eliminar un post
curl -X DELETE http://localhost:8080/api/posts/1

# Buscar por autor
curl "http://localhost:8080/api/posts/search/author?author=María"

# Buscar por título
curl "http://localhost:8080/api/posts/search/title?title=Docker"
```

## 🗄️ Estructura de la Base de Datos

### Tabla: blog_posts

| Campo | Tipo | Restricciones |
|-------|------|---------------|
| id | BIGINT | PRIMARY KEY, AUTO_INCREMENT |
| title | VARCHAR(200) | NOT NULL |
| content | TEXT | NOT NULL |
| author | VARCHAR(100) | NOT NULL |
| created_at | DATETIME | NOT NULL |
| updated_at | DATETIME | NULL |

### Índices
- Índice en `author` para búsquedas eficientes
- Índice en `created_at` para ordenamiento

## 🐳 Comandos Docker Útiles

```bash
# Detener los contenedores
docker-compose down

# Detener y eliminar volúmenes (limpia la base de datos)
docker-compose down -v

# Reconstruir las imágenes
docker-compose build

# Ver logs de un servicio específico
docker-compose logs -f mysql
docker-compose logs -f blog_app

# Acceder al contenedor MySQL
docker exec -it blog_mysql mysql -uroot -proot blog_db

# Acceder al contenedor de la aplicación
docker exec -it blog_spring_app sh

# Reiniciar solo un servicio
docker-compose restart blog_app
```

## 🔍 Verificación de Funcionamiento

1. **Verificar que MySQL está corriendo**
```bash
docker exec -it blog_mysql mysql -uroot -proot -e "SHOW DATABASES;"
```

2. **Verificar que la aplicación está corriendo**
```bash
curl http://localhost:8080/api/posts
```

3. **Ver las tablas creadas**
```bash
docker exec -it blog_mysql mysql -uroot -proot blog_db -e "SHOW TABLES;"
```

4. **Ver los posts en la base de datos**
```bash
docker exec -it blog_mysql mysql -uroot -proot blog_db -e "SELECT * FROM blog_posts;"
```

## 📊 Análisis con SonarQube

Para analizar el código con SonarQube:

1. **Iniciar SonarQube con Docker**
```bash
docker run -d --name sonarqube -p 9000:9000 sonarqube:latest
```

2. **Acceder a SonarQube**
- URL: http://localhost:9000
- Usuario: admin
- Password: admin

3. **Crear proyecto y obtener token**

4. **Ejecutar análisis**
```bash
./mvnw clean verify sonar:sonar \
  -Dsonar.projectKey=blog-crud \
  -Dsonar.host.url=http://localhost:9000 \
  -Dsonar.login=<tu-token>
```

## 🛠️ Resolución de Problemas

### La aplicación no puede conectar a MySQL

**Problema**: `Communications link failure`

**Solución**:
```bash
# Esperar a que MySQL esté completamente iniciado
docker-compose logs -f mysql

# Una vez que veas "ready for connections", reinicia la app
docker-compose restart blog_app
```

### Puerto 3306 o 8080 ya en uso

**Solución**: Modificar los puertos en `docker-compose.yml`
```yaml
ports:
  - "8081:8080"  # Para la aplicación
  - "3307:3306"  # Para MySQL
```

### Los cambios en el código no se reflejan

**Solución**: Reconstruir la imagen
```bash
docker-compose down
docker-compose build --no-cache
docker-compose up -d
```

## 📝 Validaciones

La API valida automáticamente:
- ✅ Título: obligatorio, máximo 200 caracteres
- ✅ Contenido: obligatorio
- ✅ Autor: obligatorio, máximo 100 caracteres
- ✅ Fechas: se generan automáticamente

Ejemplo de respuesta de error de validación:
```json
{
  "timestamp": "2025-01-15 10:30:00",
  "status": 400,
  "message": "Error de validación en los datos enviados",
  "path": "/api/posts",
  "errors": [
    "Campo 'title': El título es obligatorio",
    "Campo 'author': El autor es obligatorio"
  ]
}
```

## 🏆 Buenas Prácticas Implementadas

✅ Arquitectura en capas (DDD)  
✅ Principios SOLID  
✅ Separación de responsabilidades  
✅ DTOs para transferencia de datos  
✅ Mappers para conversión de objetos  
✅ Validación de datos con Bean Validation  
✅ Manejo centralizado de excepciones  
✅ Logging estructurado  
✅ Transacciones con Spring  
✅ Queries optimizadas con Spring Data JPA  
✅ Documentación completa con Javadoc  
✅ Configuración externalizada  
✅ Contenedorización con Docker

## 👨‍💻 Autor

Lab Student - Laboratorio de Programación

## 📄 Licencia

Este proyecto es de código abierto para fines educativos.