package gt.umg.prog3.tarea4.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Representa una arista (carretera) entre dos ciudades en el grafo.
 * Implementa {@link Comparable} para ordenar aristas por peso (útil en Kruskal).
 *
 * @author Programación III
 * @version 1.0
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Arista implements Comparable<Arista> {

    /** Ciudad de origen de la arista. */
    private String origen;

    /** Ciudad de destino de la arista. */
    private String destino;

    /** Distancia en kilómetros entre las dos ciudades. */
    private int distancia;

    /**
     * Compara esta arista con otra basándose en la distancia (peso).
     *
     * @param otra la otra arista con la que se compara
     * @return valor negativo, cero o positivo según si esta arista
     *         tiene menor, igual o mayor distancia que la otra
     */
    @Override
    public int compareTo(Arista otra) {
        return Integer.compare(this.distancia, otra.distancia);
    }
}
