package gt.umg.prog3.tarea4.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Representa un centro de distribución logística en la red.
 * Es el nodo (vértice) del grafo para el Ejercicio 4.
 *
 * @author Programación III
 * @version 1.0
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CentroDistribucion {

    /** Nombre descriptivo del centro de distribución. */
    private String nombre;

    /** Código único identificador del centro. */
    private String codigo;

    /** Región geográfica donde se ubica el centro. */
    private String region;
}
