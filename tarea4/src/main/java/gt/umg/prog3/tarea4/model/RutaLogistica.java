package gt.umg.prog3.tarea4.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Representa una ruta (arista ponderada) entre dos centros de distribución.
 * El peso es el tiempo estimado de traslado en horas.
 *
 * @author Programación III
 * @version 1.0
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RutaLogistica {

    /** Código del centro de distribución de origen. */
    private String codigoOrigen;

    /** Código del centro de distribución de destino. */
    private String codigoDestino;

    /** Tiempo estimado de traslado en horas. */
    private double tiempoHoras;
}
