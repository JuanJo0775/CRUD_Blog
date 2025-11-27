# 📐 Arquitectura y Buenas Prácticas - Blog CRUD

## 🏗️ Arquitectura del Proyecto

Este proyecto sigue una **arquitectura en capas** basada en **Domain-Driven Design (DDD)** y los principios **SOLID**.

### Capas de la Aplicación

```
┌─────────────────────────────────────────┐
│     PRESENTATION LAYER                  │
│  (BlogPostController)                   │
│  - Maneja peticiones HTTP               │
│  - Validación de entrada                │
│  - Respuestas REST                      │
└─────────────────────────────────────────┘
                  ↓
┌─────────────────────────────────────────┐
│     APPLICATION LAYER                   │
│  (BlogPostService, DTOs, Mappers)       │
│  - Lógica de negocio                    │
│  - Orquestación de operaciones          │
│  - Transformación de datos              │
└─────────────────────────────────────────┘
                  ↓
┌─────────────────────────────────────────┐
│     DOMAIN LAYER                        │
│  (BlogPost Entity)                      │
│  - Modelo de dominio                    │
│  - Reglas de negocio                    │
│  - Entidades del sistema                │
└─────────────────────────────────────────┘
                  ↓
┌─────────────────────────────────────────┐
│     INFRASTRUCTURE LAYER                │
│  (BlogPostRepository, Exceptions)       │
│  - Acceso a datos                       │
│  - Manejo de excepciones                │
│  - Configuración técnica                │
└─────────────────────────────────────────┘
```

---

## 🎯 Principios SOLID Aplicados

### 1. Single Responsibility Principle (SRP)

**Cada clase tiene una única responsabilidad:**

- `BlogPostController`: Solo maneja peticiones HTTP
- `BlogPostService`: Solo contiene lógica de negocio
- `BlogPostMapper`: Solo realiza conversiones entre entidades y DTOs
- `BlogPostRepository`: Solo accede a la base de datos
- `GlobalExceptionHandler`: Solo maneja excepciones

**Ejemplo:**
```java
// ✅ CORRECTO: Una responsabilidad
@Service
public class BlogPostServiceImpl implements BlogPostService {
    // Solo lógica de negocio, no acceso a datos ni manejo HTTP
}

// ❌ INCORRECTO: Múltiples responsabilidades
public class BlogPostService {
    // Lógica de negocio + acceso a BD + validaciones + logging
}
```

### 2. Open/Closed Principle (OCP)

**Abierto para extensión, cerrado para modificación:**

- Uso de interfaces (`BlogPostService`)
- Inyección de dependencias
- Fácil agregar nuevas funcionalidades sin modificar código existente

**Ejemplo:**
```java
// Interface permite extensión
public interface BlogPostService {
    BlogPostDTO createPost(CreateBlogPostRequest request);
    // Fácil agregar nuevos métodos
}

// Implementación específica
@Service
public class BlogPostServiceImpl implements BlogPostService {
    // Implementación concreta
}

// Puedes crear nuevas implementaciones sin modificar la existente
public class CachedBlogPostServiceImpl implements BlogPostService {
    // Nueva implementación con cache
}
```

### 3. Liskov Substitution Principle (LSP)

**Las implementaciones pueden sustituir a sus abstracciones:**

```java
// Cualquier implementación de BlogPostService puede usarse
private final BlogPostService blogPostService;

// Funciona con cualquier implementación válida
BlogPostService service1 = new BlogPostServiceImpl(...);
BlogPostService service2 = new CachedBlogPostServiceImpl(...);
```

### 4. Interface Segregation Principle (ISP)

**Interfaces específicas y cohesivas:**

- `BlogPostService`: Solo métodos relacionados con posts
- No forzamos a los clientes a depender de métodos que no usan

**Ejemplo:**
```java
// ✅ CORRECTO: Interface específica
public interface BlogPostService {
    BlogPostDTO createPost(CreateBlogPostRequest request);
    List<BlogPostDTO> getAllPosts();
    BlogPostDTO getPostById(Long id);
    // Solo métodos relacionados con posts
}

// ❌ INCORRECTO: Interface con métodos no relacionados
public interface BlogService {
    BlogPostDTO createPost(...);
    UserDTO createUser(...);        // No relacionado
    CommentDTO createComment(...);  // No relacionado
}
```

### 5. Dependency Inversion Principle (DIP)

**Dependencia de abstracciones, no de implementaciones concretas:**

```java
// ✅ CORRECTO: Depende de la interfaz
@Service
public class BlogPostServiceImpl implements BlogPostService {
    private final BlogPostRepository repository;  // Interface
    private final BlogPostMapper mapper;          // Componente
    
    // Inyección por constructor (inmutable)
    public BlogPostServiceImpl(
        BlogPostRepository repository,
        BlogPostMapper mapper
    ) {
        this.repository = repository;
        this.mapper = mapper;
    }
}

// ❌ INCORRECTO: Depende de implementaciones concretas
public class BlogPostService {
    private BlogPostRepositoryImpl repository = new BlogPostRepositoryImpl();
    // Acoplamiento fuerte, difícil de testear
}
```

---

## 🚫 Antipatrones Evitados

### 1. God Object (Objeto Dios)

**Evitado mediante:** Separación en múltiples clases con responsabilidades específicas.

```java
// ❌ INCORRECTO: God Object
public class BlogManager {
    // Maneja HTTP, BD, validaciones, logging, cache, etc.
}

// ✅ CORRECTO: Separación de responsabilidades
@RestController
public class BlogPostController { /* Solo HTTP */ }

@Service
public class BlogPostServiceImpl { /* Solo lógica */ }

@Repository
public interface BlogPostRepository { /* Solo datos */ }
```

### 2. Anemic Domain Model (Modelo de Dominio Anémico)

**Evitado mediante:** La entidad `BlogPost` tiene comportamiento (métodos @PrePersist, @PreUpdate).

```java
// ✅ La entidad tiene comportamiento
@Entity
public class BlogPost {
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
```

### 3. Magic Numbers/Strings

**Evitado mediante:** Uso de validaciones con mensajes claros y constantes.

```java
// ✅ CORRECTO: Validaciones explícitas
@NotBlank(message = "El título es obligatorio")
@Size(max = 200, message = "El título no puede exceder 200 caracteres")
private String title;

// ❌ INCORRECTO: Números mágicos
if (title.length() > 200) { /* 200 es un número mágico */ }
```

### 4. Exception Swallowing

**Evitado mediante:** Manejo centralizado con GlobalExceptionHandler y logging apropiado.

```java
// ✅ CORRECTO: Manejo apropiado
@ExceptionHandler(ResourceNotFoundException.class)
public ResponseEntity<ErrorResponse> handleResourceNotFoundException(
    ResourceNotFoundException ex,
    WebRequest request
) {
    log.error("Recurso no encontrado: {}", ex.getMessage());
    // Retorna respuesta apropiada
}

// ❌ INCORRECTO: Tragarse excepciones
try {
    // código
} catch (Exception e) {
    // No hacer nada
}
```

### 5. Primitive Obsession

**Evitado mediante:** Uso de DTOs y objetos de dominio en lugar de primitivos.

```java
// ✅ CORRECTO: Objetos específicos
public BlogPostDTO createPost(CreateBlogPostRequest request) {
    // request es un objeto con validaciones
}

// ❌ INCORRECTO: Primitivos sueltos
public BlogPost createPost(String title, String content, String author) {
    // Difícil de mantener, sin validaciones
}
```

---

## 📊 Calidad del Código - SonarQube

### Métricas de Calidad Esperadas

El código está diseñado para obtener excelentes resultados en SonarQube:

#### ✅ Cobertura
- **Objetivo:** > 80%
- **Implementación:** Código bien estructurado y testeable

#### ✅ Complejidad Ciclomática
- **Objetivo:** < 10 por método
- **Implementación:** Métodos pequeños y cohesivos

#### ✅ Duplicación
- **Objetivo:** < 3%
- **Implementación:** Uso de métodos helper y abstracción

#### ✅ Deuda Técnica
- **Objetivo:** Calificación A
- **Implementación:** Código limpio y bien documentado

#### ✅ Code Smells
- **Objetivo:** 0 críticos
- **Implementación:** Aplicación de buenas prácticas

### Configuración de SonarQube

Para analizar el proyecto:

```bash
# 1. Iniciar SonarQube
docker run -d --name sonarqube -p 9000:9000 sonarqube:latest

# 2. Acceder a http://localhost:9000
# Usuario: admin / Contraseña: admin

# 3. Crear proyecto y obtener token

# 4. Analizar código
./mvnw clean verify sonar:sonar \
  -Dsonar.projectKey=blog-crud \
  -Dsonar.host.url=http://localhost:9000 \
  -Dsonar.login=<tu-token>
```

### Reglas de Calidad Aplicadas

1. **Nomenclatura consistente:** Nombres descriptivos en inglés
2. **Javadoc completo:** Todas las clases y métodos públicos documentados
3. **Logging estructurado:** Uso de SLF4J con niveles apropiados
4. **Manejo de excepciones:** Captura específica, no genérica
5. **Inmutabilidad:** Uso de `final` cuando es apropiado
6. **Validaciones:** Bean Validation en todos los DTOs

---

## 📝 Documentación del Código

### Javadoc

Todas las clases, interfaces y métodos públicos están documentados:

```java
/**
 * Servicio para la gestión de posts del blog.
 * Proporciona operaciones CRUD y búsqueda de posts.
 * Sigue el principio de Single Responsibility al enfocarse
 * únicamente en la lógica de negocio de posts.
 *
 * @author Lab Student
 * @version 1.0
 * @see BlogPostServiceImpl
 */
public interface BlogPostService {
    /**
     * Crea un nuevo post del blog.
     *
     * @param request Datos del nuevo post
     * @return DTO del post creado
     * @throws IllegalArgumentException si los datos son inválidos
     */
    BlogPostDTO createPost(CreateBlogPostRequest request);
}
```

### Comentarios de Código

Los comentarios explican **por qué**, no **qué**:

```java
// ✅ CORRECTO: Explica el razonamiento
// Usamos transacciones de solo lectura para optimizar el rendimiento
@Transactional(readOnly = true)
public List<BlogPostDTO> getAllPosts() {
    // ...
}

// ❌ INCORRECTO: Explica lo obvio
// Obtiene todos los posts
public List<BlogPostDTO> getAllPosts() {
    // ...
}
```

---

## 🔐 Seguridad

### Buenas Prácticas Implementadas

1. **Validación de entrada:** Bean Validation en todos los DTOs
2. **Prevención de SQL Injection:** Uso de JPA/Spring Data
3. **Prevención de XSS:** Escapado de HTML en la interfaz web
4. **CORS configurado:** Solo durante desarrollo
5. **Logs seguros:** No se registran datos sensibles

### Validaciones

```java
@NotBlank(message = "El título es obligatorio")
@Size(max = 200, message = "El título no puede exceder 200 caracteres")
private String title;

@NotBlank(message = "El contenido es obligatorio")
private String content;

@NotBlank(message = "El autor es obligatorio")
@Size(max = 100, message = "El nombre del autor no puede exceder 100 caracteres")
private String author;
```

---

## 🚀 Performance

### Optimizaciones Implementadas

1. **Índices en BD:** Para columnas frecuentemente buscadas
2. **Transacciones de solo lectura:** Para operaciones de consulta
3. **Lazy Loading:** Configuración por defecto de JPA
4. **Connection Pooling:** Proporcionado por Spring Boot
5. **Ordenamiento en BD:** No en memoria

```sql
-- Índices para mejorar búsquedas
INDEX idx_author (author),
INDEX idx_created_at (created_at DESC),
INDEX idx_title (title)
```

```java
// Transacción de solo lectura para optimización
@Transactional(readOnly = true)
public List<BlogPostDTO> getAllPosts() {
    return blogPostRepository.findAllByOrderByCreatedAtDesc()
        .stream()
        .map(blogPostMapper::toDTO)
        .collect(Collectors.toList());
}
```

---

## 🧪 Testing

### Estructura de Tests

```java
@SpringBootTest
@TestPropertySource(properties = {
    "spring.datasource.url=jdbc:h2:mem:testdb",
    "spring.datasource.driver-class-name=org.h2.Driver",
    "spring.jpa.hibernate.ddl-auto=create-drop"
})
class BlogPostServiceTests {
    
    @Autowired
    private BlogPostService service;
    
    @Test
    void shouldCreatePost() {
        // Given
        CreateBlogPostRequest request = CreateBlogPostRequest.builder()
            .title("Test")
            .content("Content")
            .author("Author")
            .build();
        
        // When
        BlogPostDTO result = service.createPost(request);
        
        // Then
        assertNotNull(result.getId());
        assertEquals("Test", result.getTitle());
    }
}
```

---

## 📈 Métricas de Calidad

### Código Limpio

- ✅ Nombres descriptivos
- ✅ Métodos pequeños (< 20 líneas)
- ✅ Clases cohesivas
- ✅ Bajo acoplamiento
- ✅ Alto cohesión
- ✅ DRY (Don't Repeat Yourself)
- ✅ KISS (Keep It Simple, Stupid)
- ✅ YAGNI (You Aren't Gonna Need It)

### Complejidad

- ✅ Complejidad ciclomática baja
- ✅ Sin anidamiento profundo
- ✅ Flujo de control claro
- ✅ Sin código muerto

### Mantenibilidad

- ✅ Documentación completa
- ✅ Tests comprensibles
- ✅ Estructura clara
- ✅ Configuración externalizada

---

## 🎓 Conclusión

Este proyecto demuestra:

1. **Arquitectura sólida:** DDD con capas bien definidas
2. **Principios SOLID:** Aplicados consistentemente
3. **Antipatrones evitados:** Código limpio y mantenible
4. **Calidad de código:** Preparado para SonarQube
5. **Documentación completa:** Javadoc y comentarios útiles
6. **Seguridad:** Validaciones y buenas prácticas
7. **Performance:** Optimizaciones implementadas
8. **Testing:** Estructura de tests preparada

El código está listo para:
- ✅ Análisis con SonarQube
- ✅ Despliegue en producción
- ✅ Mantenimiento a largo plazo
- ✅ Extensión con nuevas funcionalidades