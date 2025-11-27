package org.example.crud_blog.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para la creación de un nuevo post del blog.
 * Encapsula los datos de entrada para crear un post, siguiendo el principio
 * de separación de responsabilidades (SRP).
 *
 * @author Lab Student
 * @version 1.0
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateBlogPostRequest {

    /**
     * Título del nuevo post.
     */
    @NotBlank(message = "El título es obligatorio")
    @Size(max = 200, message = "El título no puede exceder 200 caracteres")
    private String title;

    /**
     * Contenido del nuevo post.
     */
    @NotBlank(message = "El contenido es obligatorio")
    private String content;

    /**
     * Autor del nuevo post.
     */
    @NotBlank(message = "El autor es obligatorio")
    @Size(max = 100, message = "El nombre del autor no puede exceder 100 caracteres")
    private String author;
}