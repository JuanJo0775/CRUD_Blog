package org.example.crud_blog.infrastructure.repository;

import org.example.crud_blog.domain.entity.BlogPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio para operaciones de persistencia de BlogPost.
 * Sigue el principio de Dependency Inversion (SOLID) mediante interfaces.
 *
 * @author Lab Student
 * @version 1.0
 */
@Repository
public interface BlogPostRepository extends JpaRepository<BlogPost, Long> {

    /**
     * Obtiene todos los posts ordenados por fecha de creación descendente.
     * Los posts más recientes aparecen primero.
     *
     * @return Lista de posts ordenados por fecha de creación (más recientes primero)
     */
    List<BlogPost> findAllByOrderByCreatedAtDesc();

    /**
     * Busca posts por autor.
     *
     * @param author Nombre del autor
     * @return Lista de posts del autor especificado
     */
    List<BlogPost> findByAuthorContainingIgnoreCase(String author);

    /**
     * Busca posts por título que contenga el texto especificado.
     *
     * @param title Texto a buscar en el título
     * @return Lista de posts que contienen el texto en el título
     */
    List<BlogPost> findByTitleContainingIgnoreCase(String title);
}