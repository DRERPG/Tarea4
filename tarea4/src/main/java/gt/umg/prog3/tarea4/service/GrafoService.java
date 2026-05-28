package gt.umg.prog3.tarea4.service;

import gt.umg.prog3.tarea4.dto.Dtos;
import gt.umg.prog3.tarea4.exception.CiudadNoEncontradaException;
import gt.umg.prog3.tarea4.model.Arista;
import gt.umg.prog3.tarea4.model.GrafoRed;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * Servicio principal para operaciones sobre el grafo de ciudades guatemaltecas.
 *
 * <p>Implementa los algoritmos:</p>
 * <ul>
 *   <li>BFS (Breadth-First Search) — recorrido en anchura</li>
 *   <li>DFS (Depth-First Search) — recorrido en profundidad</li>
 *   <li>Dijkstra — camino más corto en grafos ponderados</li>
 *   <li>Detección de componentes conexas</li>
 * </ul>
 *
 * @author Programación III
 * @version 1.0
 */
@Service
public class GrafoService {

    /** Grafo compartido que se inicializa con las ciudades del ejercicio. */
    private final GrafoRed grafo;

    /**
     * Constructor que inicializa el grafo con la red de ciudades de Guatemala
     * según los datos del Ejercicio 1.
     * También agrega 'Cobán' como ciudad aislada para pruebas del Ejercicio 3.
     */
    public GrafoService() {
        this.grafo = new GrafoRed();
        inicializarGrafo();
    }

    /**
     * Inicializa el grafo con las ciudades y carreteras definidas en la tarea.
     */
    private void inicializarGrafo() {
        // Ciudades (vértices)
        grafo.agregarCiudad("Guatemala");
        grafo.agregarCiudad("Antigua");
        grafo.agregarCiudad("Chimaltenango");
        grafo.agregarCiudad("Escuintla");
        grafo.agregarCiudad("Amatitlán");

        // Carreteras (aristas ponderadas)
        grafo.agregarCarretera("Guatemala", "Antigua", 45);
        grafo.agregarCarretera("Guatemala", "Chimaltenango", 54);
        grafo.agregarCarretera("Chimaltenango", "Antigua", 20);
        grafo.agregarCarretera("Guatemala", "Escuintla", 60);
        grafo.agregarCarretera("Escuintla", "Antigua", 52);
        grafo.agregarCarretera("Guatemala", "Amatitlán", 28);
        grafo.agregarCarretera("Amatitlán", "Escuintla", 38);

        // Cobán como ciudad aislada (sin conexiones) — Ejercicio 3, req. 15
        grafo.agregarCiudad("Cobán");
    }

    /**
     * Retorna el grafo completo de ciudades.
     *
     * @return instancia del grafo
     */
    public GrafoRed obtenerGrafo() {
        return grafo;
    }

    /**
     * Agrega una nueva ciudad al grafo.
     * Lanza excepción si la ciudad ya existe (HTTP 400).
     *
     * @param ciudad nombre de la ciudad
     * @throws gt.umg.prog3.tarea4.exception.CiudadDuplicadaException si ya existe
     */
    public void agregarCiudad(String ciudad) {
        if (grafo.existeCiudad(ciudad)) {
            throw new gt.umg.prog3.tarea4.exception.CiudadDuplicadaException(
                "La ciudad '" + ciudad + "' ya existe en el grafo."
            );
        }
        grafo.agregarCiudad(ciudad);
    }

    // ════════════════════════════════════════════════════════════
    // EJERCICIO 2 — BFS
    // ════════════════════════════════════════════════════════════

    /**
     * Realiza un recorrido BFS (anchura) desde una ciudad inicial.
     * Explora nivel por nivel usando una cola (FIFO).
     *
     * <p>Complejidad: O(V + E)</p>
     *
     * @param ciudadInicio ciudad desde la que inicia el recorrido
     * @return DTO con el orden de visita, ciudad inicio y total visitadas
     * @throws CiudadNoEncontradaException si la ciudad inicial no existe
     */
    public Dtos.RecorridoResponse bfs(String ciudadInicio) {
        validarCiudad(ciudadInicio);

        List<String> visitados = new ArrayList<>();
        Set<String> vistos = new LinkedHashSet<>();
        Queue<String> cola = new LinkedList<>();

        cola.offer(ciudadInicio);
        vistos.add(ciudadInicio);

        while (!cola.isEmpty()) {
            String actual = cola.poll();
            visitados.add(actual);

            for (Arista vecino : grafo.obtenerVecinos(actual)) {
                if (!vistos.contains(vecino.getDestino())) {
                    vistos.add(vecino.getDestino());
                    cola.offer(vecino.getDestino());
                }
            }
        }

        return new Dtos.RecorridoResponse("BFS", ciudadInicio, visitados, visitados.size());
    }

    // ════════════════════════════════════════════════════════════
    // EJERCICIO 2 — DFS
    // ════════════════════════════════════════════════════════════

    /**
     * Realiza un recorrido DFS (profundidad) desde una ciudad inicial.
     * Explora tan profundo como sea posible antes de retroceder (recursivo).
     *
     * <p>Complejidad: O(V + E)</p>
     *
     * @param ciudadInicio ciudad desde la que inicia el recorrido
     * @return DTO con el orden de visita, ciudad inicio y total visitadas
     * @throws CiudadNoEncontradaException si la ciudad inicial no existe
     */
    public Dtos.RecorridoResponse dfs(String ciudadInicio) {
        validarCiudad(ciudadInicio);

        List<String> resultado = new ArrayList<>();
        Set<String> visitados = new LinkedHashSet<>();

        dfsRecursivo(ciudadInicio, visitados, resultado);

        return new Dtos.RecorridoResponse("DFS", ciudadInicio, resultado, resultado.size());
    }

    /**
     * Método recursivo interno para DFS.
     *
     * @param ciudad    ciudad actual en el recorrido
     * @param visitados conjunto de ciudades ya visitadas
     * @param resultado lista donde se acumula el orden de visita
     */
    private void dfsRecursivo(String ciudad, Set<String> visitados, List<String> resultado) {
        visitados.add(ciudad);
        resultado.add(ciudad);

        for (Arista vecino : grafo.obtenerVecinos(ciudad)) {
            if (!visitados.contains(vecino.getDestino())) {
                dfsRecursivo(vecino.getDestino(), visitados, resultado);
            }
        }
    }

    // ════════════════════════════════════════════════════════════
    // EJERCICIO 2 — Componentes Conexas
    // ════════════════════════════════════════════════════════════

    /**
     * Detecta y retorna todas las componentes conexas del grafo.
     * Usa DFS iterando sobre ciudades no visitadas.
     *
     * @return DTO con total de componentes y la lista de ciudades de cada una
     */
    public Dtos.ComponentesResponse componentesConexas() {
        Set<String> visitados = new LinkedHashSet<>();
        List<List<String>> componentes = new ArrayList<>();

        for (String ciudad : grafo.obtenerCiudades()) {
            if (!visitados.contains(ciudad)) {
                List<String> componente = new ArrayList<>();
                dfsRecursivo(ciudad, visitados, componente);
                componentes.add(componente);
            }
        }

        return new Dtos.ComponentesResponse(componentes.size(), componentes);
    }

    // ════════════════════════════════════════════════════════════
    // EJERCICIO 3 — Dijkstra
    // ════════════════════════════════════════════════════════════

    /**
     * Implementa el algoritmo de Dijkstra para hallar la ruta más corta
     * entre dos ciudades del grafo ponderado.
     *
     * <p>Complejidad: O((V + E) log V) con cola de prioridad.</p>
     * <p>Restricción: No funciona con pesos negativos.</p>
     *
     * @param origen  ciudad de partida
     * @param destino ciudad de llegada
     * @return DTO con la ruta, distancia total y mensaje de estado
     * @throws CiudadNoEncontradaException si alguna ciudad no existe
     */
    public Dtos.RutaCortaResponse rutaCorta(String origen, String destino) {
        validarCiudad(origen);
        validarCiudad(destino);

        Map<String, Integer> dist = new HashMap<>();
        Map<String, String> previo = new HashMap<>();
        Set<String> procesados = new HashSet<>();

        // Inicializar distancias en infinito
        for (String c : grafo.obtenerCiudades()) {
            dist.put(c, Integer.MAX_VALUE);
        }
        dist.put(origen, 0);

        // Cola de prioridad: [distancia, ciudad]
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        List<String> ciudadesList = new ArrayList<>(grafo.obtenerCiudades());
        pq.offer(new int[]{0, ciudadesList.indexOf(origen)});

        // Versión con mapa para nombres de ciudad
        PriorityQueue<Map.Entry<Integer, String>> cola = new PriorityQueue<>(
            Comparator.comparingInt(Map.Entry::getKey)
        );
        cola.offer(Map.entry(0, origen));

        while (!cola.isEmpty()) {
            Map.Entry<Integer, String> actual = cola.poll();
            String u = actual.getValue();
            int distActual = actual.getKey();

            if (procesados.contains(u)) continue;
            procesados.add(u);

            if (u.equals(destino)) break; // Llegamos al destino

            for (Arista vecino : grafo.obtenerVecinos(u)) {
                String v = vecino.getDestino();
                int peso = vecino.getDistancia();

                if (dist.get(u) != Integer.MAX_VALUE && dist.get(u) + peso < dist.getOrDefault(v, Integer.MAX_VALUE)) {
                    dist.put(v, dist.get(u) + peso);
                    previo.put(v, u);
                    cola.offer(Map.entry(dist.get(v), v));
                }
            }
        }

        // Reconstruir ruta
        if (dist.getOrDefault(destino, Integer.MAX_VALUE) == Integer.MAX_VALUE) {
            return new Dtos.RutaCortaResponse(origen, destino, Collections.emptyList(), 0,
                "Sin ruta disponible entre " + origen + " y " + destino);
        }

        List<String> ruta = reconstruirRuta(previo, origen, destino);
        int distanciaTotal = dist.get(destino);

        return new Dtos.RutaCortaResponse(origen, destino, ruta, distanciaTotal,
            "Ruta encontrada: " + distanciaTotal + " km");
    }

    /**
     * Retorna la distancia mínima desde el origen a TODAS las ciudades del grafo.
     *
     * @param origen ciudad de partida
     * @return DTO con mapa ciudad → distancia (o "Inalcanzable")
     * @throws CiudadNoEncontradaException si la ciudad no existe
     */
    public Dtos.DistanciasResponse todasLasDistancias(String origen) {
        validarCiudad(origen);

        Map<String, Integer> dist = new HashMap<>();
        Set<String> procesados = new HashSet<>();

        for (String c : grafo.obtenerCiudades()) {
            dist.put(c, Integer.MAX_VALUE);
        }
        dist.put(origen, 0);

        PriorityQueue<Map.Entry<Integer, String>> cola = new PriorityQueue<>(
            Comparator.comparingInt(Map.Entry::getKey)
        );
        cola.offer(Map.entry(0, origen));

        while (!cola.isEmpty()) {
            Map.Entry<Integer, String> actual = cola.poll();
            String u = actual.getValue();

            if (procesados.contains(u)) continue;
            procesados.add(u);

            for (Arista vecino : grafo.obtenerVecinos(u)) {
                String v = vecino.getDestino();
                int peso = vecino.getDistancia();

                if (dist.get(u) != Integer.MAX_VALUE && dist.get(u) + peso < dist.getOrDefault(v, Integer.MAX_VALUE)) {
                    dist.put(v, dist.get(u) + peso);
                    cola.offer(Map.entry(dist.get(v), v));
                }
            }
        }

        // Construir respuesta con etiquetas legibles
        Map<String, String> resultado = new LinkedHashMap<>();
        for (Map.Entry<String, Integer> entry : dist.entrySet()) {
            if (entry.getKey().equals(origen)) continue;
            String valor = entry.getValue() == Integer.MAX_VALUE
                ? "Inalcanzable"
                : entry.getValue() + " km";
            resultado.put(entry.getKey(), valor);
        }

        return new Dtos.DistanciasResponse(origen, resultado);
    }

    // ════════════════════════════════════════════════════════════
    // Utilidades internas
    // ════════════════════════════════════════════════════════════

    /**
     * Reconstruye el camino desde el origen al destino usando el mapa de predecesores.
     *
     * @param previo  mapa ciudad → ciudad previa en la ruta óptima
     * @param origen  ciudad de inicio
     * @param destino ciudad final
     * @return lista de ciudades que forman la ruta (de origen a destino)
     */
    private List<String> reconstruirRuta(Map<String, String> previo, String origen, String destino) {
        LinkedList<String> ruta = new LinkedList<>();
        String actual = destino;

        while (actual != null) {
            ruta.addFirst(actual);
            actual = previo.get(actual);
        }

        if (!ruta.getFirst().equals(origen)) {
            return Collections.emptyList();
        }

        return ruta;
    }

    /**
     * Valida que una ciudad exista en el grafo.
     *
     * @param ciudad nombre de la ciudad a validar
     * @throws CiudadNoEncontradaException si la ciudad no existe
     */
    private void validarCiudad(String ciudad) {
        if (!grafo.existeCiudad(ciudad)) {
            throw new CiudadNoEncontradaException(
                "La ciudad '" + ciudad + "' no existe en el grafo."
            );
        }
    }
}
