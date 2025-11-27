package org.example.crud_blog.infrastructure.exception;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Clase que representa la respuesta estándar de error de la API.
 * Proporciona información detallada sobre errores ocurridos.
 * Sigue el principio Single Responsibility al enfocarse únicamente
 * en representar errores de forma estructurada.
 *
 * @author Lab Student
 * @version 1.0
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorResponse {

    /**
     * Marca temporal del error.
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime timestamp;

    /**
     * Código de estado HTTP.
     */
    private int status;

    /**
     * Mensaje descriptivo del error.
     */
    private String message;

    /**
     * Ruta donde ocurrió el error.
     */
    private String path;

    /**
     * Lista de errores de validación (opcional).
     */
    private List<String> errors;
}