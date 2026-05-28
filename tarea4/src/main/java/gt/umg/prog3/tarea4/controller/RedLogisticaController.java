package gt.umg.prog3.tarea4.controller;

import gt.umg.prog3.tarea4.dto.Dtos;
import gt.umg.prog3.tarea4.model.CentroDistribucion;
import gt.umg.prog3.tarea4.model.RutaLogistica;
import gt.umg.prog3.tarea4.service.RedLogisticaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Controlador REST para la API de análisis de la red logística (Ejercicio 4).
 *
 * <p>Expone endpoints para gestión de centros de distribución y rutas,
 * análisis de grafos y búsqueda de rutas óptimas.</p>
 *
 * @author Programación III
 * @version 1.0
 */
@RestController
@RequestMapping("/api/red")
public class RedLogisticaController {

    /** Servicio con la lógica de la red logística. */
    private final RedLogisticaService redService;

    /**
     * Constructor con inyección del servicio de red logística.
     *
     * @param redService servicio de la red logística
     */
    public RedLogisticaController(RedLogisticaService redService) {
        this.redService = redService;
    }

    // ════════════════════════════════════════════════════════════
    // Req. 17 — POST /api/red/centros
    // ════════════════════════════════════════════════════════════

    /**
     * Crea un nuevo centro de distribución en la red logística.
     *
     * <p>Endpoint: POST /api/red/centros</p>
     *
     * @param request DTO con nombre, código y región del centro
     * @return el centro creado con HTTP 201
     */
    @PostMapping("/centros")
    public ResponseEntity<CentroDistribucion> crearCentro(@RequestBody Dtos.CentroRequest request) {
        CentroDistribucion centro = redService.crearCentro(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(centro);
    }

    // ════════════════════════════════════════════════════════════
    // Req. 18 — POST /api/red/rutas
    // ════════════════════════════════════════════════════════════

    /**
     * Agrega una ruta entre dos centros de distribución con su tiempo estimado.
     *
     * <p>Endpoint: POST /api/red/rutas</p>
     *
     * @param request DTO con códigos origen/destino y tiempo en horas
     * @return la ruta creada con HTTP 201
     */
    @PostMapping("/rutas")
    public ResponseEntity<RutaLogistica> agregarRuta(@RequestBody Dtos.RutaRequest request) {
        RutaLogistica ruta = redService.agregarRuta(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ruta);
    }

    // ════════════════════════════════════════════════════════════
    // Req. 19 — GET /api/red/ruta-optima
    // ════════════════════════════════════════════════════════════

    /**
     * Encuentra la ruta más rápida entre dos centros usando Dijkstra.
     *
     * <p>Endpoint: GET /api/red/ruta-optima?desde={codigo}&amp;hasta={codigo}</p>
     *
     * @param desde código del centro de origen
     * @param hasta código del centro de destino
     * @return DTO con la ruta óptima y tiempo total
     */
    @GetMapping("/ruta-optima")
    public ResponseEntity<Dtos.RutaOptimaResponse> rutaOptima(
            @RequestParam String desde,
            @RequestParam String hasta) {
        return ResponseEntity.ok(redService.rutaOptima(desde, hasta));
    }

    // ════════════════════════════════════════════════════════════
    // Req. 20 — GET /api/red/cobertura
    // ════════════════════════════════════════════════════════════

    /**
     * Retorna todos los centros alcanzables desde un punto de origen (BFS).
     *
     * <p>Endpoint: GET /api/red/cobertura?desde={codigo}</p>
     *
     * @param desde código del centro de origen
     * @return lista de códigos de centros alcanzables
     */
    @GetMapping("/cobertura")
    public ResponseEntity<List<String>> cobertura(@RequestParam String desde) {
        return ResponseEntity.ok(redService.cobertura(desde));
    }

    // ════════════════════════════════════════════════════════════
    // Req. 21 — GET /api/red/centro-critico
    // ════════════════════════════════════════════════════════════

    /**
     * Identifica el centro con mayor grado de conexión (hub principal).
     *
     * <p>Endpoint: GET /api/red/centro-critico</p>
     *
     * @return mapa con el código del hub, su nombre, región y grado de conexión
     */
    @GetMapping("/centro-critico")
    public ResponseEntity<Map<String, Object>> centroCritico() {
        return ResponseEntity.ok(redService.centroCritico());
    }

    // ════════════════════════════════════════════════════════════
    // Req. 22 — GET /api/red/analisis
    // ════════════════════════════════════════════════════════════

    /**
     * Retorna un análisis completo de la red logística.
     *
     * <p>Incluye: total de centros, total de rutas, si el grafo es conexo
     * y el centro más conectado.</p>
     *
     * <p>Endpoint: GET /api/red/analisis</p>
     *
     * @return DTO con el análisis completo de la red
     */
    @GetMapping("/analisis")
    public ResponseEntity<Dtos.AnalisisRedResponse> analisis() {
        return ResponseEntity.ok(redService.analisis());
    }
}
