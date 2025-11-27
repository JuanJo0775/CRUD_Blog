# 🚀 Guía de Despliegue - Blog CRUD

Esta guía te llevará paso a paso para desplegar exitosamente la aplicación.

## ✅ Checklist Pre-Despliegue

Antes de comenzar, asegúrate de tener:

- [ ] Docker Desktop instalado y corriendo
- [ ] Puerto 8080 disponible
- [ ] Puerto 3306 disponible
- [ ] Al menos 2GB de RAM libre
- [ ] 5GB de espacio en disco

## 📂 Paso 1: Organizar la Estructura del Proyecto

Verifica que tu proyecto tenga esta estructura:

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
│   │       └── application.properties
│   └── test/
├── init-db/
│   └── 01-init.sql
├── docker-compose.yml
├── Dockerfile
├── pom.xml
└── README.md
```

## 📝 Paso 2: Crear el Directorio init-db

```bash
# En la raíz del proyecto
mkdir -p init-db
```

Luego copia el archivo `01-init.sql` en este directorio.

## 🔍 Paso 3: Verificar Archivos Críticos

### 3.1 Verificar docker-compose.yml

Debe tener este contenido exacto:

```yaml
version: '3.8'

services:
  mysql:
    image: mysql:8.0
    container_name: blog_mysql
    environment:
      MYSQL_ROOT_PASSWORD: root
      MYSQL_DATABASE: blog_db
      MYSQL_USER: bloguser
      MYSQL_PASSWORD: blogpass
    ports:
      - "3306:3306"
    volumes:
      - mysql_data:/var/lib/mysql
      - ./init-db:/docker-entrypoint-initdb.d
    networks:
      - blog_network
    healthcheck:
      test: ["CMD", "mysqladmin", "ping", "-h", "localhost", "-u", "root", "-proot"]
      interval: 10s
      timeout: 5s
      retries: 5

  blog_app:
    build:
      context: .
      dockerfile: Dockerfile
    container_name: blog_spring_app
    depends_on:
      mysql:
        condition: service_healthy
    environment:
      SPRING_DATASOURCE_URL: jdbc:mysql://mysql:3306/blog_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
      SPRING_DATASOURCE_USERNAME: root
      SPRING_DATASOURCE_PASSWORD: root
    ports:
      - "8080:8080"
    networks:
      - blog_network
    restart: on-failure

volumes:
  mysql_data:

networks:
  blog_network:
    driver: bridge
```

### 3.2 Verificar Dockerfile

Debe contener:

```dockerfile
FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY .mvn .mvn
COPY mvnw .
COPY mvnw.cmd .
RUN ./mvnw dependency:go-offline -B
COPY src ./src
RUN ./mvnw clean package -DskipTests

FROM eclipse-temurin:17-jre-alpine
RUN addgroup -S spring && adduser -S spring -G spring
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
USER spring:spring
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

## 🚀 Paso 4: Desplegar la Aplicación

### 4.1 Limpiar despliegues anteriores (si existen)

```bash
docker-compose down -v
```

### 4.2 Construir e iniciar los contenedores

```bash
docker-compose up -d --build
```

**Nota**: Este proceso puede tomar 5-10 minutos la primera vez porque:
- Descarga las imágenes de Docker
- Compila la aplicación Java
- Inicializa la base de datos

### 4.3 Monitorear el despliegue

```bash
# Ver logs en tiempo real
docker-compose logs -f

# O solo de MySQL
docker-compose logs -f mysql

# O solo de la aplicación
docker-compose logs -f blog_app
```

**¿Qué buscar?**

En los logs de **MySQL**, debes ver:
```
mysql_1     | ready for connections
```

En los logs de **blog_app**, debes ver:
```
Started CrudBlogApplication in X.XXX seconds
```

## ✅ Paso 5: Verificar el Despliegue

### 5.1 Verificar que los contenedores están corriendo

```bash
docker-compose ps
```

Debes ver:
```
NAME                  STATUS              PORTS
blog_mysql            Up (healthy)        0.0.0.0:3306->3306/tcp
blog_spring_app       Up                  0.0.0.0:8080->8080/tcp
```

### 5.2 Probar la API

```bash
# Obtener todos los posts (debe devolver array vacío al inicio)
curl http://localhost:8080/api/posts
```

**Respuesta esperada**: `[]`

### 5.3 Crear un post de prueba

```bash
curl -X POST http://localhost:8080/api/posts \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Primer Post",
    "content": "Este es mi primer post de prueba",
    "author": "Usuario Prueba"
  }'
```

**Respuesta esperada**:
```json
{
  "id": 1,
  "title": "Primer Post",
  "content": "Este es mi primer post de prueba",
  "author": "Usuario Prueba",
  "createdAt": "2025-01-15 10:30:45",
  "updatedAt": "2025-01-15 10:30:45"
}
```

### 5.4 Verificar en la base de datos

```bash
docker exec -it blog_mysql mysql -uroot -proot blog_db -e "SELECT * FROM blog_posts;"
```

## 🐛 Solución de Problemas Comunes

### Problema 1: "Communications link failure"

**Causa**: MySQL no ha terminado de inicializar

**Solución**:
```bash
# Esperar 30 segundos y reiniciar la app
docker-compose restart blog_app

# Verificar logs
docker-compose logs -f blog_app
```

### Problema 2: "Port already in use"

**Causa**: Otro servicio usa el puerto 8080 o 3306

**Solución**:

Opción A - Liberar el puerto:
```bash
# En Windows
netstat -ano | findstr :8080
taskkill /PID <PID> /F

# En Linux/Mac
lsof -i :8080
kill -9 <PID>
```

Opción B - Cambiar puerto en docker-compose.yml:
```yaml
ports:
  - "8081:8080"  # Cambia 8080 por 8081
```

### Problema 3: "Cannot connect to Docker daemon"

**Causa**: Docker Desktop no está corriendo

**Solución**:
1. Abre Docker Desktop
2. Espera a que el ícono se ponga verde
3. Vuelve a ejecutar `docker-compose up -d`

### Problema 4: Cambios en código no se reflejan

**Solución**:
```bash
# Detener contenedores
docker-compose down

# Reconstruir sin cache
docker-compose build --no-cache

# Iniciar de nuevo
docker-compose up -d
```

### Problema 5: Error de compilación Maven

**Solución**:
```bash
# Limpiar cache de Maven local
./mvnw clean

# Reconstruir
docker-compose up -d --build
```

## 🧪 Paso 6: Pruebas Completas

Ejecuta estas pruebas para verificar todo:

```bash
# 1. Crear varios posts
curl -X POST http://localhost:8080/api/posts \
  -H "Content-Type: application/json" \
  -d '{"title":"Post 1","content":"Contenido 1","author":"Juan"}'

curl -X POST http://localhost:8080/api/posts \
  -H "Content-Type: application/json" \
  -d '{"title":"Post 2","content":"Contenido 2","author":"María"}'

curl -X POST http://localhost:8080/api/posts \
  -H "Content-Type: application/json" \
  -d '{"title":"Post 3","content":"Contenido 3","author":"Juan"}'

# 2. Obtener todos los posts
curl http://localhost:8080/api/posts

# 3. Obtener post por ID
curl http://localhost:8080/api/posts/1

# 4. Buscar por autor
curl "http://localhost:8080/api/posts/search/author?author=Juan"

# 5. Actualizar post
curl -X PUT http://localhost:8080/api/posts/1 \
  -H "Content-Type: application/json" \
  -d '{"title":"Post Actualizado","content":"Contenido actualizado","author":"Juan"}'

# 6. Eliminar post
curl -X DELETE http://localhost:8080/api/posts/3

# 7. Verificar que se eliminó
curl http://localhost:8080/api/posts
```

## 🎯 Paso 7: Acceso desde Navegador

También puedes probar desde el navegador:

1. **Ver todos los posts**: http://localhost:8080/api/posts
2. **Ver post específico**: http://localhost:8080/api/posts/1
3. **Buscar por autor**: http://localhost:8080/api/posts/search/author?author=Juan

Para crear, actualizar y eliminar, necesitarás usar herramientas como:
- Postman
- Insomnia
- Thunder Client (extensión de VS Code)
- cURL desde terminal

## 📊 Paso 8: Verificación con SonarQube (Opcional)

```bash
# 1. Iniciar SonarQube
docker run -d --name sonarqube -p 9000:9000 sonarqube:latest

# 2. Esperar a que inicie (2-3 minutos)
# Acceder a http://localhost:9000

# 3. Login (admin/admin)

# 4. Crear proyecto y obtener token

# 5. Analizar código
./mvnw clean verify sonar:sonar \
  -Dsonar.projectKey=blog-crud \
  -Dsonar.host.url=http://localhost:9000 \
  -Dsonar.login=<tu-token>
```

## 🎉 ¡Despliegue Exitoso!

Si llegaste hasta aquí y todas las pruebas funcionan, ¡felicitaciones! Tu aplicación está desplegada correctamente.

### Próximos pasos

- Agregar más posts de prueba
- Probar todas las funcionalidades
- Revisar los logs para entender el flujo
- Experimentar con la API

### Detener la aplicación

Cuando termines:
```bash
# Detener sin eliminar datos
docker-compose stop

# Detener y eliminar contenedores (mantiene datos)
docker-compose down

# Detener y eliminar todo (incluyendo datos)
docker-compose down -v
```

## 📞 Ayuda Adicional

Si encuentras problemas no listados aquí:

1. Revisa los logs: `docker-compose logs -f`
2. Verifica que Docker Desktop esté corriendo
3. Asegúrate de tener suficiente memoria RAM
4. Revisa que los puertos estén libres
5. Intenta reconstruir desde cero: `docker-compose down -v && docker-compose up -d --build`