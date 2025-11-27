package org.example.crud_blog.application.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * DTO para transferir datos de BlogPost entre capas.
 * Sigue el principio de Dependency Inversion (SOLID) al no depender de la entidad directamente en la API.
 *
 * @author Lab Student
 * @version 1.0
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BlogPostDTO {

    /**
     * Identificador del post (solo lectura).
     */
    private Long id;

    /**
     * Título del post.
     */
    @NotBlank(message = "El título es obligatorio")
    @Size(max = 200, message = "El título no puede exceder 200 caracteres")
    private String title;

    /**
     * Contenido del post.
     */
    @NotBlank(message = "El contenido es obligatorio")
    private String content;

    /**
     * Autor del post.
     */
    @NotBlank(message = "El autor es obligatorio")
    @Size(max = 100, message = "El nombre del autor no puede exceder 100 caracteres")
    private String author;

    /**
     * Fecha de creación (solo lectura).
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;

    /**
     * Fecha de última actualización (solo lectura).
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updatedAt;
}