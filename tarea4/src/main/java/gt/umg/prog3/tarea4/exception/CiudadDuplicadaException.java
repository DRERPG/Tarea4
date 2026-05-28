package gt.umg.prog3.tarea4.exception;

/**
 * Excepción lanzada cuando se intenta agregar una ciudad que ya existe en el grafo.
 *
 * <p>Produce una respuesta HTTP 400 (Bad Request) cuando es manejada
 * por {@link GlobalExceptionHandler}.</p>
 *
 * @author Programación III
 * @version 1.0
 */
public class CiudadDuplicadaException extends RuntimeException {

    /**
     * Construye la excepción con un mensaje descriptivo.
     *
     * @param mensaje mensaje que explica el conflicto de duplicado
     */
    public CiudadDuplicadaException(String mensaje) {
        super(mensaje);
    }
}
