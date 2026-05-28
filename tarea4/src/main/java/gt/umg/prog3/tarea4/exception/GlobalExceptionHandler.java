package gt.umg.prog3.tarea4.exception;

import gt.umg.prog3.tarea4.dto.Dtos;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

/**
 * Manejador global de excepciones para toda la API REST.
 * Centraliza el manejo de errores y retorna respuestas JSON consistentes.
 *
 * <p>Usa {@link ControllerAdvice} para interceptar excepciones lanzadas
 * en cualquier controlador de la aplicación.</p>
 *
 * @author Programación III
 * @version 1.0
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Maneja excepciones de ciudad no encontrada.
     * Retorna HTTP 404 con mensaje descriptivo.
     *
     * @param ex la excepción capturada
     * @return respuesta con estado 404 y cuerpo JSON de error
     */
    @ExceptionHandler(CiudadNoEncontradaException.class)
    public ResponseEntity<Dtos.ErrorResponse> handleCiudadNoEncontrada(CiudadNoEncontradaException ex) {
        Dtos.ErrorResponse error = new Dtos.ErrorResponse(404, ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    /**
     * Maneja excepciones de ciudad duplicada.
     * Retorna HTTP 400 con mensaje descriptivo.
     *
     * @param ex la excepción capturada
     * @return respuesta con estado 400 y cuerpo JSON de error
     */
    @ExceptionHandler(CiudadDuplicadaException.class)
    public ResponseEntity<Dtos.ErrorResponse> handleCiudadDuplicada(CiudadDuplicadaException ex) {
        Dtos.ErrorResponse error = new Dtos.ErrorResponse(400, ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    /**
     * Maneja argumentos ilegales genéricos (como duplicados vía IllegalArgumentException).
     * Retorna HTTP 400.
     *
     * @param ex la excepción capturada
     * @return respuesta con estado 400 y cuerpo JSON de error
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Dtos.ErrorResponse> handleIllegalArgument(IllegalArgumentException ex) {
        Dtos.ErrorResponse error = new Dtos.ErrorResponse(400, ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    /**
     * Maneja cualquier excepción no controlada explícitamente.
     * Retorna HTTP 500 con mensaje genérico.
     *
     * @param ex la excepción capturada
     * @return respuesta con estado 500 y cuerpo JSON de error
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Dtos.ErrorResponse> handleGeneral(Exception ex) {
        Dtos.ErrorResponse error = new Dtos.ErrorResponse(500, "Error interno del servidor: " + ex.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
}
