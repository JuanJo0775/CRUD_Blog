package org.example.crud_blog.presentation.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.crud_blog.application.dto.BlogPostDTO;
import org.example.crud_blog.application.dto.CreateBlogPostRequest;
import org.example.crud_blog.application.dto.UpdateBlogPostRequest;
import org.example.crud_blog.application.service.BlogPostService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para operaciones CRUD de posts del blog.
 * Sigue el principio Single Responsibility al enfocarse solo en manejo de peticiones HTTP.
 *
 * Endpoints disponibles:
 * - POST   /api/posts          : Crear nuevo post
 * - GET    /api/posts          : Obtener todos los posts
 * - GET    /api/posts/{id}     : Obtener post por ID
 * - PUT    /api/posts/{id}     : Actualizar post
 * - DELETE /api/posts/{id}     : Eliminar post
 * - GET    /api/posts/search/author?author={name} : Buscar por autor
 * - GET    /api/posts/search/title?title={text}   : Buscar por título
 *
 * @author Lab Student
 * @version 1.0
 */
@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "*")
public class BlogPostController {

    private final BlogPostService blogPostService;

    /**
     * Crea un nuevo post del blog.
     *
     * @param request Datos del nuevo post (validados)
     * @return ResponseEntity con el post creado y código 201
     */
    @PostMapping
    public ResponseEntity<BlogPostDTO> createPost(@Valid @RequestBody CreateBlogPostRequest request) {
        log.info("Petición recibida para crear post: {}", request.getTitle());

        BlogPostDTO createdPost = blogPostService.createPost(request);
        return new ResponseEntity<>(createdPost, HttpStatus.CREATED);
    }

    /**
     * Obtiene todos los posts del blog ordenados por fecha (más recientes primero).
     *
     * @return Lista de todos los posts
     */
    @GetMapping
    public ResponseEntity<List<BlogPostDTO>> getAllPosts() {
        log.info("Petición recibida para obtener todos los posts");

        List<BlogPostDTO> posts = blogPostService.getAllPosts();
        return ResponseEntity.ok(posts);
    }

    /**
     * Obtiene un post específico por su ID.
     *
     * @param id ID del post a buscar
     * @return Post encontrado
     */
    @GetMapping("/{id}")
    public ResponseEntity<BlogPostDTO> getPostById(@PathVariable Long id) {
        log.info("Petición recibida para obtener post con ID: {}", id);

        BlogPostDTO post = blogPostService.getPostById(id);
        return ResponseEntity.ok(post);
    }

    /**
     * Actualiza un post existente.
     *
     * @param id ID del post a actualizar
     * @param request Nuevos datos del post (validados)
     * @return Post actualizado
     */
    @PutMapping("/{id}")
    public ResponseEntity<BlogPostDTO> updatePost(
            @PathVariable Long id,
            @Valid @RequestBody UpdateBlogPostRequest request) {

        log.info("Petición recibida para actualizar post con ID: {}", id);

        BlogPostDTO updatedPost = blogPostService.updatePost(id, request);
        return ResponseEntity.ok(updatedPost);
    }

    /**
     * Elimina un post por su ID.
     *
     * @param id ID del post a eliminar
     * @return Respuesta sin contenido (204)
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePost(@PathVariable Long id) {
        log.info("Petición recibida para eliminar post con ID: {}", id);

        blogPostService.deletePost(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Busca posts por autor.
     *
     * @param author Nombre del autor a buscar
     * @return Lista de posts del autor
     */
    @GetMapping("/search/author")
    public ResponseEntity<List<BlogPostDTO>> getPostsByAuthor(@RequestParam String author) {
        log.info("Petición recibida para buscar posts del autor: {}", author);

        List<BlogPostDTO> posts = blogPostService.getPostsByAuthor(author);
        return ResponseEntity.ok(posts);
    }

    /**
     * Busca posts por título.
     *
     * @param title Texto a buscar en el título
     * @return Lista de posts que contienen el texto en el título
     */
    @GetMapping("/search/title")
    public ResponseEntity<List<BlogPostDTO>> getPostsByTitle(@RequestParam String title) {
        log.info("Petición recibida para buscar posts con título: {}", title);

        List<BlogPostDTO> posts = blogPostService.getPostsByTitle(title);
        return ResponseEntity.ok(posts);
    }
}