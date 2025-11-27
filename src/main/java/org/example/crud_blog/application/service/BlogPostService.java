package org.example.crud_blog.application.service;

import org.example.crud_blog.application.dto.BlogPostDTO;
import org.example.crud_blog.application.dto.CreateBlogPostRequest;
import org.example.crud_blog.application.dto.UpdateBlogPostRequest;
import org.example.crud_blog.infrastructure.exception.ResourceNotFoundException;

import java.util.List;

/**
 * Interface del servicio de BlogPost.
 * Sigue el principio de Dependency Inversion (SOLID) mediante abstracción.
 * Permite cambiar la implementación sin afectar a los clientes.
 *
 * @author Lab Student
 * @version 1.0
 */
public interface BlogPostService {

    /**
     * Crea un nuevo post del blog.
     *
     * @param request Datos del nuevo post
     * @return DTO del post creado
     */
    BlogPostDTO createPost(CreateBlogPostRequest request);

    /**
     * Obtiene todos los posts ordenados por fecha de creación (más recientes primero).
     *
     * @return Lista de posts
     */
    List<BlogPostDTO> getAllPosts();

    /**
     * Obtiene un post por su ID.
     *
     * @param id ID del post
     * @return DTO del post encontrado
     * @throws ResourceNotFoundException si el post no existe
     */
    BlogPostDTO getPostById(Long id);

    /**
     * Actualiza un post existente.
     *
     * @param id ID del post a actualizar
     * @param request Nuevos datos del post
     * @return DTO del post actualizado
     * @throws ResourceNotFoundException si el post no existe
     */
    BlogPostDTO updatePost(Long id, UpdateBlogPostRequest request);

    /**
     * Elimina un post por su ID.
     *
     * @param id ID del post a eliminar
     * @throws ResourceNotFoundException si el post no existe
     */
    void deletePost(Long id);

    /**
     * Busca posts por autor.
     *
     * @param author Nombre del autor a buscar
     * @return Lista de posts del autor
     */
    List<BlogPostDTO> getPostsByAuthor(String author);

    /**
     * Busca posts por título.
     *
     * @param title Texto a buscar en el título
     * @return Lista de posts que contienen el texto en el título
     */
    List<BlogPostDTO> getPostsByTitle(String title);
}