# 🚀 Guía Completa de Despliegue - Blog CRUD Application

## 📋 Tabla de Contenidos
1. [Estructura del Proyecto](#estructura-del-proyecto)
2. [Instalación de Archivos](#instalación-de-archivos)
3. [Verificación Pre-Despliegue](#verificación-pre-despliegue)
4. [Despliegue con Docker](#despliegue-con-docker)
5. [Acceso a la Aplicación](#acceso-a-la-aplicación)
6. [Solución de Problemas](#solución-de-problemas)
7. [Comandos Útiles](#comandos-útiles)

---

## 📂 Estructura del Proyecto

Tu proyecto debe tener esta estructura final:

```
CRUD_Blog/
├── src/
│   ├── main/
│   │   ├── java/org/example/crud_blog/
│   │   │   ├── CrudBlogApplication.java
│   │   │   ├── application/
│   │   │   │   ├── dto/
│   │   │   │   ├── mapper/
│   │   │   │   └── service/
│   │   │   ├── domain/
│   │   │   │   └── entity/
│   │   │   ├── infrastructure/
│   │   │   │   ├── exception/
│   │   │   │   └── repository/
│   │   │   └── presentation/
│   │   │       └── controller/
│   │   └── resources/
│   │       ├── static/
│   │       │   └── index.html          
│   │       └── application.properties 
│   └── test/
├── init-db/
│   └── 01-init.sql                     
├── docker-compose.yml
├── Dockerfile
├── pom.xml
└── README.md
```

---

## 📥 Instalación de Archivos

### Paso 1: Crear el directorio init-db

```bash
# Desde la raíz del proyecto
mkdir -p init-db
```

### Paso 2: Crear el archivo 01-init.sql

Crea el archivo `init-db/01-init.sql` con el contenido del script SQL proporcionado.

### Paso 3: Crear el directorio static

```bash
# Crear directorio para recursos estáticos
mkdir -p src/main/resources/static
```

### Paso 4: Crear el archivo index.html

Crea el archivo `src/main/resources/static/index.html` con el contenido HTML proporcionado.

### Paso 5: Actualizar application.properties

Reemplaza el contenido de `src/main/resources/application.properties` con el archivo proporcionado.

---

## ✅ Verificación Pre-Despliegue

### Checklist de Verificación

- [ ] ✅ Docker Desktop instalado y corriendo
- [ ] ✅ Puerto 8080 disponible
- [ ] ✅ Puerto 3306 disponible
- [ ] ✅ Archivo `init-db/01-init.sql` creado
- [ ] ✅ Archivo `src/main/resources/static/index.html` creado
- [ ] ✅ Archivo `src/main/resources/application.properties` actualizado
- [ ] ✅ Archivo `docker-compose.yml` presente
- [ ] ✅ Archivo `Dockerfile` presente

### Verificar puertos disponibles

**Windows:**
```cmd
netstat -ano | findstr :8080
netstat -ano | findstr :3306
```

**Linux/Mac:**
```bash
lsof -i :8080
lsof -i :3306
```

Si hay procesos usando estos puertos, detenerlos o cambiar los puertos en `docker-compose.yml`.

---

## 🐳 Despliegue con Docker

### Paso 1: Limpiar despliegues anteriores (si existen)

```bash
docker-compose down -v
```

### Paso 2: Construir e iniciar los contenedores

```bash
docker-compose up -d --build
```

**Nota:** Este proceso puede tomar 5-10 minutos la primera vez.

### Paso 3: Monitorear el despliegue

```bash
# Ver logs en tiempo real de todos los servicios
docker-compose logs -f

# Ver solo logs de MySQL
docker-compose logs -f mysql

# Ver solo logs de la aplicación Spring Boot
docker-compose logs -f blog_app
```

### Paso 4: Verificar que los contenedores están corriendo

```bash
docker-compose ps
```

**Salida esperada:**
```
NAME                  STATUS              PORTS
blog_mysql            Up (healthy)        0.0.0.0:3306->3306/tcp
blog_spring_app       Up                  0.0.0.0:8080->8080/tcp
```

### Paso 5: Esperar a que la aplicación esté lista

Busca en los logs este mensaje:

```
Started CrudBlogApplication in X.XXX seconds
```

---

## 🌐 Acceso a la Aplicación

### Interfaz Web

Abre tu navegador y visita:

```
http://localhost:8080
```

Deberías ver una interfaz moderna con:
- Formulario para crear posts
- Lista de posts recientes (con 3 posts de ejemplo)
- Botones para editar y eliminar posts

### API REST

También puedes acceder directamente a la API:

**Obtener todos los posts:**
```bash
curl http://localhost:8080/api/posts
```

**Crear un post:**
```bash
curl -X POST http://localhost:8080/api/posts \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Mi Primer Post",
    "content": "Este es el contenido de mi primer post",
    "author": "Tu Nombre"
  }'
```

**Obtener un post por ID:**
```bash
curl http://localhost:8080/api/posts/1
```

**Actualizar un post:**
```bash
curl -X PUT http://localhost:8080/api/posts/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Post Actualizado",
    "content": "Contenido actualizado",
    "author": "Tu Nombre"
  }'
```

**Eliminar un post:**
```bash
curl -X DELETE http://localhost:8080/api/posts/1
```

**Buscar por autor:**
```bash
curl "http://localhost:8080/api/posts/search/author?author=Juan"
```

**Buscar por título:**
```bash
curl "http://localhost:8080/api/posts/search/title?title=Spring"
```

---

## 🔧 Solución de Problemas

### Problema 1: Error "Communications link failure"

**Causa:** MySQL no ha terminado de inicializar.

**Solución:**
```bash
# Esperar 30 segundos y reiniciar la aplicación
docker-compose restart blog_app

# Verificar logs
docker-compose logs -f blog_app
```

### Problema 2: Puerto 8080 o 3306 en uso

**Causa:** Otro servicio está usando los puertos.

**Solución Windows:**
```cmd
# Encontrar el proceso
netstat -ano | findstr :8080

# Matar el proceso (reemplaza PID)
taskkill /PID <PID> /F
```

**Solución Linux/Mac:**
```bash
# Encontrar el proceso
lsof -i :8080

# Matar el proceso (reemplaza PID)
kill -9 <PID>
```

**O cambiar el puerto en docker-compose.yml:**
```yaml
ports:
  - "8081:8080"  # Cambia 8080 por 8081
```

### Problema 3: La interfaz web no carga

**Verificar que el archivo index.html está en la ubicación correcta:**
```
src/main/resources/static/index.html
```

**Reconstruir la imagen:**
```bash
docker-compose down
docker-compose up -d --build
```

### Problema 4: Error de CORS en el navegador

**Solución:** El controlador ya tiene `@CrossOrigin(origins = "*")` configurado.

Si persiste, verifica en `BlogPostController.java`:
```java
@CrossOrigin(origins = "*")
public class BlogPostController {
    // ...
}
```

### Problema 5: La base de datos está vacía

**Verificar que el script se ejecutó:**
```bash
docker exec -it blog_mysql mysql -uroot -proot blog_db -e "SELECT COUNT(*) FROM blog_posts;"
```

Si no hay datos:
```bash
# Recrear todo desde cero
docker-compose down -v
docker-compose up -d --build
```

### Problema 6: Cambios en el código no se reflejan

**Solución:**
```bash
# Detener contenedores
docker-compose down

# Reconstruir sin cache
docker-compose build --no-cache

# Iniciar de nuevo
docker-compose up -d
```

---

## 📋 Comandos Útiles

### Gestión de Contenedores

```bash
# Ver estado de los contenedores
docker-compose ps

# Ver logs en tiempo real
docker-compose logs -f

# Detener contenedores (mantiene datos)
docker-compose stop

# Iniciar contenedores detenidos
docker-compose start

# Detener y eliminar contenedores (mantiene volúmenes)
docker-compose down

# Detener y eliminar TODO (incluyendo datos)
docker-compose down -v

# Reiniciar un servicio específico
docker-compose restart blog_app

# Reconstruir un servicio específico
docker-compose build blog_app

# Ver recursos usados
docker stats
```

### Gestión de Base de Datos

```bash
# Acceder a MySQL
docker exec -it blog_mysql mysql -uroot -proot blog_db

# Ejecutar consulta desde terminal
docker exec -it blog_mysql mysql -uroot -proot blog_db -e "SELECT * FROM blog_posts;"

# Ver estructura de la tabla
docker exec -it blog_mysql mysql -uroot -proot blog_db -e "DESCRIBE blog_posts;"

# Contar posts
docker exec -it blog_mysql mysql -uroot -proot blog_db -e "SELECT COUNT(*) FROM blog_posts;"

# Respaldar base de datos
docker exec blog_mysql mysqldump -uroot -proot blog_db > backup.sql

# Restaurar base de datos
docker exec -i blog_mysql mysql -uroot -proot blog_db < backup.sql
```

### Gestión de la Aplicación

```bash
# Ver logs de la aplicación
docker-compose logs -f blog_app

# Ver logs de las últimas 100 líneas
docker-compose logs --tail=100 blog_app

# Acceder al contenedor de la aplicación
docker exec -it blog_spring_app sh

# Ver archivo JAR generado
docker exec -it blog_spring_app ls -lh /app/
```

### Limpieza

```bash
# Eliminar contenedores detenidos
docker container prune

# Eliminar imágenes no usadas
docker image prune

# Eliminar volúmenes no usados
docker volume prune

# Limpieza completa del sistema
docker system prune -a --volumes
```

---

## 🧪 Pruebas de Funcionalidad

### Prueba 1: Crear posts desde la interfaz

1. Abre http://localhost:8080
2. Completa el formulario con título, autor y contenido
3. Haz clic en "Publicar Post"
4. Verifica que el post aparece en la lista

### Prueba 2: Editar un post

1. Haz clic en el botón "✏️ Editar" de un post
2. Modifica el contenido en el modal
3. Haz clic en "Guardar Cambios"
4. Verifica que los cambios se reflejan

### Prueba 3: Eliminar un post

1. Haz clic en el botón "🗑️ Eliminar" de un post
2. Confirma la eliminación
3. Verifica que el post desaparece de la lista

### Prueba 4: Verificar persistencia

1. Crea varios posts
2. Detén los contenedores: `docker-compose stop`
3. Inicia los contenedores: `docker-compose start`
4. Abre http://localhost:8080
5. Verifica que todos los posts siguen ahí

---

## 🎉 ¡Despliegue Exitoso!

Si has llegado hasta aquí y todas las pruebas funcionan, ¡felicitaciones!

Tu aplicación está completamente funcional con:
- ✅ Backend Spring Boot
- ✅ Base de datos MySQL
- ✅ Interfaz web moderna y elegante
- ✅ Todo ejecutándose en contenedores Docker
- ✅ Datos persistentes
- ✅ API REST completamente funcional

### Próximos pasos

1. **Probar todas las funcionalidades** desde la interfaz web
2. **Experimentar con la API** usando cURL o Postman
3. **Revisar los logs** para entender el flujo de la aplicación
4. **Crear posts de prueba** con diferentes contenidos
5. **Verificar la persistencia** reiniciando los contenedores

### Detener la aplicación cuando termines

```bash
# Detener sin eliminar datos
docker-compose stop

# Detener y eliminar contenedores (mantiene datos en volúmenes)
docker-compose down

# Detener y eliminar TODO (incluyendo datos)
docker-compose down -v
```

---

## 📞 Soporte

Si encuentras problemas:

1. Revisa los logs: `docker-compose logs -f`
2. Verifica que Docker Desktop esté corriendo
3. Asegúrate de tener suficiente memoria RAM (mínimo 2GB)
4. Revisa que los puertos 8080 y 3306 estén libres
5. Intenta reconstruir desde cero: `docker-compose down -v && docker-compose up -d --build`

---

**¡Disfruta tu aplicación Blog CRUD!** 🎊