package gt.umg.prog3.tarea4.util;

import gt.umg.prog3.tarea4.model.GrafoRed;

import java.util.*;

/**
 * Clase utilitaria con métodos de apoyo para análisis de grafos.
 *
 * <p>Proporciona funciones auxiliares que complementan los servicios principales
 * como cálculo de grados, validación de grafos y formateo de resultados.</p>
 *
 * @author Programación III
 * @version 1.0
 */
public class GrafoUtils {

    /**
     * Constructor privado para evitar instanciación de clase utilitaria.
     */
    private GrafoUtils() {
        throw new UnsupportedOperationException("Clase utilitaria, no instanciar.");
    }

    /**
     * Calcula el grado (número de vecinos) de una ciudad en el grafo.
     *
     * @param grafo  instancia del grafo
     * @param ciudad nombre de la ciudad
     * @return grado del vértice; 0 si la ciudad no existe
     */
    public static int calcularGrado(GrafoRed grafo, String ciudad) {
        return grafo.obtenerVecinos(ciudad).size();
    }

    /**
     * Verifica si el grafo es completamente conexo usando BFS desde el primer vértice.
     *
     * @param grafo instancia del grafo
     * @return {@code true} si todos los vértices están conectados entre sí
     */
    public static boolean esConexo(GrafoRed grafo) {
        if (grafo.obtenerCiudades().isEmpty()) return true;

        String inicio = grafo.obtenerCiudades().iterator().next();
        Set<String> visitados = new HashSet<>();
        Queue<String> cola = new LinkedList<>();

        cola.offer(inicio);
        visitados.add(inicio);

        while (!cola.isEmpty()) {
            String actual = cola.poll();
            grafo.obtenerVecinos(actual).forEach(a -> {
                if (!visitados.contains(a.getDestino())) {
                    visitados.add(a.getDestino());
                    cola.offer(a.getDestino());
                }
            });
        }

        return visitados.size() == grafo.totalCiudades();
    }

    /**
     * Retorna la ciudad con mayor grado de conexión en el grafo.
     *
     * @param grafo instancia del grafo
     * @return nombre de la ciudad más conectada; cadena vacía si el grafo está vacío
     */
    public static String ciudadMasConectada(GrafoRed grafo) {
        String hub = "";
        int maxGrado = -1;

        for (String ciudad : grafo.obtenerCiudades()) {
            int grado = grafo.obtenerVecinos(ciudad).size();
            if (grado > maxGrado) {
                maxGrado = grado;
                hub = ciudad;
            }
        }

        return hub;
    }

    /**
     * Formatea un valor de distancia como cadena legible.
     * Retorna "Inalcanzable" si la distancia es {@link Integer#MAX_VALUE}.
     *
     * @param distancia valor de distancia en kilómetros
     * @return cadena formateada (ej. "45 km" o "Inalcanzable")
     */
    public static String formatearDistancia(int distancia) {
        return distancia == Integer.MAX_VALUE ? "Inalcanzable" : distancia + " km";
    }
}
