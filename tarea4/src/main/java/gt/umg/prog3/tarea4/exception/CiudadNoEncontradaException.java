package gt.umg.prog3.tarea4.exception;

/**
 * Excepción lanzada cuando se intenta acceder a una ciudad o recurso
 * que no existe en el grafo.
 *
 * <p>Produce una respuesta HTTP 404 (Not Found) cuando es manejada
 * por {@link GlobalExceptionHandler}.</p>
 *
 * @author Programación III
 * @version 1.0
 */
public class CiudadNoEncontradaException extends RuntimeException {

    /**
     * Construye la excepción con un mensaje descriptivo.
     *
     * @param mensaje mensaje que explica qué recurso no fue encontrado
     */
    public CiudadNoEncontradaException(String mensaje) {
        super(mensaje);
    }
}
