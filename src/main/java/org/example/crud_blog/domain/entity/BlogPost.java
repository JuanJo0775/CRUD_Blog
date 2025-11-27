package org.example.crud_blog.domain.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Entidad que representa un post del blog.
 * Sigue el principio de Single Responsibility (SOLID) al enfocarse únicamente en la representación de datos.
 *
 * @author Lab Student
 * @version 1.0
 */
@Entity
@Table(name = "blog_posts")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BlogPost {

    /**
     * Identificador único del post.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Título del post del blog.
     * No puede estar vacío y tiene un límite de 200 caracteres.
     */
    @NotBlank(message = "El título no puede estar vacío")
    @Size(max = 200, message = "El título no puede exceder 200 caracteres")
    @Column(nullable = false, length = 200)
    private String title;

    /**
     * Contenido completo del post.
     * No puede estar vacío.
     */
    @NotBlank(message = "El contenido no puede estar vacío")
    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    /**
     * Nombre del autor del post.
     * No puede estar vacío y tiene un límite de 100 caracteres.
     */
    @NotBlank(message = "El autor no puede estar vacío")
    @Size(max = 100, message = "El nombre del autor no puede exceder 100 caracteres")
    @Column(nullable = false, length = 100)
    private String author;

    /**
     * Fecha y hora de creación del post.
     * Se establece automáticamente al crear el registro.
     */
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    /**
     * Fecha y hora de la última actualización del post.
     * Se actualiza automáticamente cada vez que se modifica el registro.
     */
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    /**
     * Método callback ejecutado antes de persistir la entidad.
     * Establece la fecha de creación automáticamente.
     */
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Método callback ejecutado antes de actualizar la entidad.
     * Actualiza la fecha de modificación automáticamente.
     */
    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}