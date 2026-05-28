package gt.umg.prog3.tarea4.model;

import lombok.Getter;

import java.util.*;

/**
 * Representa un grafo no dirigido y ponderado mediante lista de adyacencia.
 * Cada nodo es una ciudad (String) y cada arista es una carretera con distancia en km.
 *
 * <p>Complejidad de memoria: O(V + E), eficiente para grafos dispersos.</p>
 *
 * @author Programación III
 * @version 1.0
 */
@Getter
public class GrafoRed {

    /**
     * Mapa de adyacencia: ciudad → lista de [ciudadVecina, distancia].
     */
    private final Map<String, List<Arista>> adyacencia;

    /**
     * Constructor que inicializa el grafo vacío.
     */
    public GrafoRed() {
        this.adyacencia = new LinkedHashMap<>();
    }

    /**
     * Agrega una ciudad (vértice) al grafo.
     * No permite ciudades duplicadas.
     *
     * @param ciudad nombre de la ciudad a agregar
     * @throws IllegalArgumentException si la ciudad ya existe en el grafo
     */
    public void agregarCiudad(String ciudad) {
        if (adyacencia.containsKey(ciudad)) {
            throw new IllegalArgumentException("La ciudad '" + ciudad + "' ya existe en el grafo.");
        }
        adyacencia.put(ciudad, new ArrayList<>());
    }

    /**
     * Agrega una carretera (arista no dirigida y ponderada) entre dos ciudades.
     * Si alguna ciudad no existe, la agrega automáticamente.
     *
     * @param origen     ciudad de origen
     * @param destino    ciudad de destino
     * @param distancia  distancia en kilómetros
     */
    public void agregarCarretera(String origen, String destino, int distancia) {
        adyacencia.putIfAbsent(origen, new ArrayList<>());
        adyacencia.putIfAbsent(destino, new ArrayList<>());

        adyacencia.get(origen).add(new Arista(origen, destino, distancia));
        adyacencia.get(destino).add(new Arista(destino, origen, distancia)); // No dirigido
    }

    /**
     * Retorna la lista de aristas (vecinos) de una ciudad dada.
     *
     * @param ciudad nombre de la ciudad
     * @return lista de aristas salientes; lista vacía si la ciudad no existe
     */
    public List<Arista> obtenerVecinos(String ciudad) {
        return adyacencia.getOrDefault(ciudad, Collections.emptyList());
    }

    /**
     * Retorna el conjunto de todas las ciudades del grafo.
     *
     * @return conjunto de nombres de ciudades
     */
    public Set<String> obtenerCiudades() {
        return adyacencia.keySet();
    }

    /**
     * Verifica si una ciudad existe en el grafo.
     *
     * @param ciudad nombre de la ciudad
     * @return {@code true} si la ciudad existe; {@code false} en caso contrario
     */
    public boolean existeCiudad(String ciudad) {
        return adyacencia.containsKey(ciudad);
    }

    /**
     * Retorna el total de ciudades (vértices) en el grafo.
     *
     * @return número de ciudades
     */
    public int totalCiudades() {
        return adyacencia.size();
    }

    /**
     * Retorna el total de aristas (carreteras) en el grafo.
     * Divide entre 2 porque cada arista no dirigida se almacena dos veces.
     *
     * @return número de carreteras
     */
    public int totalAristas() {
        int suma = adyacencia.values().stream().mapToInt(List::size).sum();
        return suma / 2;
    }

    /**
     * Imprime el grafo en consola mostrando cada ciudad y sus vecinos.
     */
    public void imprimirGrafo() {
        System.out.println("=== Red de Ciudades ===");
        for (Map.Entry<String, List<Arista>> entry : adyacencia.entrySet()) {
            System.out.print(entry.getKey() + " → ");
            for (Arista a : entry.getValue()) {
                System.out.print("[" + a.getDestino() + ", " + a.getDistancia() + "km] ");
            }
            System.out.println();
        }
    }
}
