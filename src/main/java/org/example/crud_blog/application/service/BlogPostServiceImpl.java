package org.example.crud_blog.application.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.crud_blog.application.dto.BlogPostDTO;
import org.example.crud_blog.application.dto.CreateBlogPostRequest;
import org.example.crud_blog.application.dto.UpdateBlogPostRequest;
import org.example.crud_blog.application.mapper.BlogPostMapper;
import org.example.crud_blog.application.service.BlogPostService;
import org.example.crud_blog.domain.entity.BlogPost;
import org.example.crud_blog.infrastructure.exception.ResourceNotFoundException;
import org.example.crud_blog.infrastructure.repository.BlogPostRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementación del servicio de BlogPost.
 * Sigue principios SOLID:
 * - Single Responsibility: Solo gestiona lógica de negocio de posts
 * - Open/Closed: Abierto para extensión mediante la interfaz
 * - Liskov Substitution: Implementa correctamente la interfaz
 * - Interface Segregation: Interface específica y cohesiva
 * - Dependency Inversion: Depende de abstracciones (interfaces)
 *
 * @author Lab Student
 * @version 1.0
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class BlogPostServiceImpl implements BlogPostService {

    private final BlogPostRepository blogPostRepository;
    private final BlogPostMapper blogPostMapper;

    /**
     * {@inheritDoc}
     */
    @Override
    public BlogPostDTO createPost(CreateBlogPostRequest request) {
        log.info("Creando nuevo post con título: {}", request.getTitle());

        BlogPost blogPost = blogPostMapper.toEntity(request);
        BlogPost savedPost = blogPostRepository.save(blogPost);

        log.info("Post creado exitosamente con ID: {}", savedPost.getId());
        return blogPostMapper.toDTO(savedPost);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional(readOnly = true)
    public List<BlogPostDTO> getAllPosts() {
        log.info("Obteniendo todos los posts");

        return blogPostRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(blogPostMapper::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional(readOnly = true)
    public BlogPostDTO getPostById(Long id) {
        log.info("Buscando post con ID: {}", id);

        BlogPost blogPost = findPostByIdOrThrow(id);
        return blogPostMapper.toDTO(blogPost);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public BlogPostDTO updatePost(Long id, UpdateBlogPostRequest request) {
        log.info("Actualizando post con ID: {}", id);

        BlogPost blogPost = findPostByIdOrThrow(id);
        blogPostMapper.updateEntity(blogPost, request);
        BlogPost updatedPost = blogPostRepository.save(blogPost);

        log.info("Post actualizado exitosamente");
        return blogPostMapper.toDTO(updatedPost);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void deletePost(Long id) {
        log.info("Eliminando post con ID: {}", id);

        BlogPost blogPost = findPostByIdOrThrow(id);
        blogPostRepository.delete(blogPost);

        log.info("Post eliminado exitosamente");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional(readOnly = true)
    public List<BlogPostDTO> getPostsByAuthor(String author) {
        log.info("Buscando posts del autor: {}", author);

        return blogPostRepository.findByAuthorContainingIgnoreCase(author)
                .stream()
                .map(blogPostMapper::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional(readOnly = true)
    public List<BlogPostDTO> getPostsByTitle(String title) {
        log.info("Buscando posts con título que contenga: {}", title);

        return blogPostRepository.findByTitleContainingIgnoreCase(title)
                .stream()
                .map(blogPostMapper::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * Método helper para buscar un post por ID o lanzar excepción.
     * Evita duplicación de código (DRY principle).
     *
     * @param id ID del post a buscar
     * @return Post encontrado
     * @throws ResourceNotFoundException si no se encuentra el post
     */
    private BlogPost findPostByIdOrThrow(Long id) {
        return blogPostRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Post no encontrado con ID: " + id));
    }
}