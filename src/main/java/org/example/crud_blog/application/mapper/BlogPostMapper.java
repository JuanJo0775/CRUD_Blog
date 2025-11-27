package org.example.crud_blog.application.mapper;

import org.example.crud_blog.application.dto.BlogPostDTO;
import org.example.crud_blog.application.dto.CreateBlogPostRequest;
import org.example.crud_blog.application.dto.UpdateBlogPostRequest;
import org.example.crud_blog.domain.entity.BlogPost;
import org.springframework.stereotype.Component;

/**
 * Mapper para convertir entre entidades y DTOs.
 * Sigue el principio Single Responsibility (SOLID) al encapsular la lógica de conversión.
 * Evita el antipatrón God Object al mantener una responsabilidad específica.
 *
 * @author Lab Student
 * @version 1.0
 */
@Component
public class BlogPostMapper {

    /**
     * Convierte una entidad BlogPost a BlogPostDTO.
     *
     * @param entity Entidad a convertir
     * @return DTO con los datos de la entidad
     */
    public BlogPostDTO toDTO(BlogPost entity) {
        if (entity == null) {
            return null;
        }

        return BlogPostDTO.builder()
                .id(entity.getId())
                .title(entity.getTitle())
                .content(entity.getContent())
                .author(entity.getAuthor())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

    /**
     * Convierte un CreateBlogPostRequest a entidad BlogPost.
     *
     * @param request DTO con los datos de creación
     * @return Entidad BlogPost creada
     */
    public BlogPost toEntity(CreateBlogPostRequest request) {
        if (request == null) {
            return null;
        }

        return BlogPost.builder()
                .title(request.getTitle())
                .content(request.getContent())
                .author(request.getAuthor())
                .build();
    }

    /**
     * Actualiza una entidad BlogPost existente con los datos del UpdateBlogPostRequest.
     *
     * @param entity Entidad a actualizar
     * @param request DTO con los nuevos datos
     */
    public void updateEntity(BlogPost entity, UpdateBlogPostRequest request) {
        if (entity == null || request == null) {
            return;
        }

        entity.setTitle(request.getTitle());
        entity.setContent(request.getContent());
        entity.setAuthor(request.getAuthor());
    }
}