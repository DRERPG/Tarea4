package gt.umg.prog3.tarea4.controller;

import gt.umg.prog3.tarea4.dto.Dtos;
import gt.umg.prog3.tarea4.model.Arista;
import gt.umg.prog3.tarea4.model.GrafoRed;
import gt.umg.prog3.tarea4.service.GrafoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

/**
 * Controlador REST para los Ejercicios 1, 2 y 3 de la Tarea 4.
 *
 * <p>Expone endpoints para:</p>
 * <ul>
 *   <li>Obtener la red de ciudades en formato JSON</li>
 *   <li>Recorridos BFS y DFS</li>
 *   <li>Componentes conexas</li>
 *   <li>Ruta más corta y distancias mínimas (Dijkstra)</li>
 * </ul>
 *
 * @author Programación III
 * @version 1.0
 */
@RestController
@RequestMapping("/api/grafos")
public class GrafoController {

    /** Servicio que contiene la lógica de grafos. */
    private final GrafoService grafoService;

    /**
     * Constructor con inyección de dependencia del servicio de grafos.
     *
     * @param grafoService servicio de grafos
     */
    public GrafoController(GrafoService grafoService) {
        this.grafoService = grafoService;
    }

    // ════════════════════════════════════════════════════════════
    // Ejercicio 1 — Red de Ciudades
    // ════════════════════════════════════════════════════════════

    /**
     * Retorna el grafo completo de ciudades con sus conexiones en formato JSON.
     *
     * <p>Endpoint: GET /api/grafos/red-ciudades</p>
     *
     * @return DTO con el mapa de ciudades, total de vértices y aristas
     */
    @GetMapping("/red-ciudades")
    public ResponseEntity<Dtos.GrafoResponse> getRedCiudades() {
        GrafoRed grafo = grafoService.obtenerGrafo();

        Map<String, List<Dtos.VecinoDto>> ciudadesMap = new LinkedHashMap<>();

        for (String ciudad : grafo.obtenerCiudades()) {
            List<Dtos.VecinoDto> vecinos = new ArrayList<>();
            for (Arista a : grafo.obtenerVecinos(ciudad)) {
                vecinos.add(new Dtos.VecinoDto(a.getDestino(), a.getDistancia()));
            }
            ciudadesMap.put(ciudad, vecinos);
        }

        Dtos.GrafoResponse response = new Dtos.GrafoResponse(
            ciudadesMap,
            grafo.totalCiudades(),
            grafo.totalAristas()
        );

        return ResponseEntity.ok(response);
    }

    /**
     * Agrega una nueva ciudad al grafo.
     * Retorna HTTP 400 si la ciudad ya existe.
     *
     * <p>Endpoint: POST /api/grafos/ciudad?nombre={nombre}</p>
     *
     * @param nombre nombre de la ciudad a agregar
     * @return mensaje de confirmación
     */
    @PostMapping("/ciudad")
    public ResponseEntity<String> agregarCiudad(@RequestParam String nombre) {
        grafoService.agregarCiudad(nombre);
        return ResponseEntity.ok("Ciudad '" + nombre + "' agregada correctamente.");
    }

    // ════════════════════════════════════════════════════════════
    // Ejercicio 2 — BFS / DFS / Componentes
    // ════════════════════════════════════════════════════════════

    /**
     * Realiza un recorrido BFS desde la ciudad indicada.
     * Retorna HTTP 404 si la ciudad no existe.
     *
     * <p>Endpoint: GET /api/grafos/bfs?inicio={ciudad}</p>
     *
     * @param inicio nombre de la ciudad inicial
     * @return DTO con orden de visita y total de ciudades visitadas
     */
    @GetMapping("/bfs")
    public ResponseEntity<Dtos.RecorridoResponse> bfs(@RequestParam String inicio) {
        return ResponseEntity.ok(grafoService.bfs(inicio));
    }

    /**
     * Realiza un recorrido DFS desde la ciudad indicada.
     * Retorna HTTP 404 si la ciudad no existe.
     *
     * <p>Endpoint: GET /api/grafos/dfs?inicio={ciudad}</p>
     *
     * @param inicio nombre de la ciudad inicial
     * @return DTO con orden de visita y total de ciudades visitadas
     */
    @GetMapping("/dfs")
    public ResponseEntity<Dtos.RecorridoResponse> dfs(@RequestParam String inicio) {
        return ResponseEntity.ok(grafoService.dfs(inicio));
    }

    /**
     * Retorna el número y los miembros de cada componente conexa del grafo.
     *
     * <p>Endpoint: GET /api/grafos/componentes-conexas</p>
     *
     * @return DTO con total de componentes y ciudades de cada una
     */
    @GetMapping("/componentes-conexas")
    public ResponseEntity<Dtos.ComponentesResponse> componentesConexas() {
        return ResponseEntity.ok(grafoService.componentesConexas());
    }

    // ════════════════════════════════════════════════════════════
    // Ejercicio 3 — Dijkstra
    // ════════════════════════════════════════════════════════════

    /**
     * Calcula la ruta más corta entre dos ciudades usando el algoritmo de Dijkstra.
     *
     * <p>Endpoint: GET /api/grafos/ruta-corta?origen={ciudad}&amp;destino={ciudad}</p>
     *
     * @param origen  ciudad de partida
     * @param destino ciudad de llegada
     * @return DTO con la ruta, distancia total y mensaje de estado
     */
    @GetMapping("/ruta-corta")
    public ResponseEntity<Dtos.RutaCortaResponse> rutaCorta(
            @RequestParam String origen,
            @RequestParam String destino) {
        return ResponseEntity.ok(grafoService.rutaCorta(origen, destino));
    }

    /**
     * Retorna la distancia mínima desde una ciudad de origen a todas las demás.
     *
     * <p>Endpoint: GET /api/grafos/distancias?origen={ciudad}</p>
     *
     * @param origen ciudad de partida
     * @return DTO con mapa ciudad → distancia (o "Inalcanzable")
     */
    @GetMapping("/distancias")
    public ResponseEntity<Dtos.DistanciasResponse> distancias(@RequestParam String origen) {
        return ResponseEntity.ok(grafoService.todasLasDistancias(origen));
    }
}
