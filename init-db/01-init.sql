-- =====================================================
-- Script de Inicialización de Base de Datos
-- Blog CRUD Application
-- =====================================================

-- Usar la base de datos
USE blog_db;

-- Crear tabla blog_posts si no existe
CREATE TABLE IF NOT EXISTS blog_posts (
                                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                          title VARCHAR(200) NOT NULL,
    content TEXT NOT NULL,
    author VARCHAR(100) NOT NULL,
    created_at DATETIME NOT NULL,
    updated_at DATETIME NULL,

    -- Índices para mejorar el rendimiento de las búsquedas
    INDEX idx_author (author),
    INDEX idx_created_at (created_at DESC),
    INDEX idx_title (title)
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Insertar datos de ejemplo (opcional - comentar si no desea datos de prueba)
INSERT INTO blog_posts (title, content, author, created_at, updated_at) VALUES
                                                                            (
                                                                                'Bienvenido a Mi Blog',
                                                                                'Este es el primer post de mi blog personal. Aquí compartiré mis pensamientos, experiencias y aprendizajes sobre desarrollo de software, tecnología y más. ¡Espero que disfrutes el contenido!',
                                                                                'Administrador',
                                                                                NOW(),
                                                                                NOW()
                                                                            ),
                                                                            (
                                                                                'Introducción a Spring Boot',
                                                                                'Spring Boot es un framework increíble que simplifica el desarrollo de aplicaciones Java. Con su configuración automática y convenciones sobre configuración, puedes tener una aplicación funcionando en minutos. En este post exploraremos sus características principales.',
                                                                                'Juan Pérez',
                                                                                DATE_SUB(NOW(), INTERVAL 1 DAY),
                                                                                DATE_SUB(NOW(), INTERVAL 1 DAY)
                                                                            ),
                                                                            (
                                                                                'Docker y Contenedores',
                                                                                'Docker ha revolucionado la forma en que desplegamos aplicaciones. Los contenedores nos permiten empaquetar aplicaciones con todas sus dependencias, garantizando que funcionen de la misma manera en cualquier entorno. Hoy veremos cómo dockerizar una aplicación Spring Boot.',
                                                                                'María García',
                                                                                DATE_SUB(NOW(), INTERVAL 2 DAY),
                                                                                DATE_SUB(NOW(), INTERVAL 2 DAY)
                                                                            );

-- Verificar que los datos se insertaron correctamente
SELECT
    COUNT(*) as total_posts,
    MAX(created_at) as ultimo_post
FROM blog_posts;

-- Mostrar los posts insertados
SELECT
    id,
    title,
    author,
    created_at
FROM blog_posts
ORDER BY created_at DESC;