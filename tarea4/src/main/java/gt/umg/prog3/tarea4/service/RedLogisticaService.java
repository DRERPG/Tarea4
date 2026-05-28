package gt.umg.prog3.tarea4.service;

import gt.umg.prog3.tarea4.dto.Dtos;
import gt.umg.prog3.tarea4.exception.CiudadDuplicadaException;
import gt.umg.prog3.tarea4.exception.CiudadNoEncontradaException;
import gt.umg.prog3.tarea4.model.CentroDistribucion;
import gt.umg.prog3.tarea4.model.RutaLogistica;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * Servicio para gestión y análisis de la red logística (Ejercicio 4).
 *
 * <p>Mantiene un grafo de centros de distribución con rutas ponderadas
 * (tiempo en horas). Implementa:</p>
 * <ul>
 *   <li>CRUD de centros y rutas</li>
 *   <li>Dijkstra para ruta óptima</li>
 *   <li>BFS para cobertura de alcance</li>
 *   <li>Análisis de hub principal (centro más conectado)</li>
 * </ul>
 *
 * @author Programación III
 * @version 1.0
 */
@Service
public class RedLogisticaService {

    /** Mapa de centros registrados: código → CentroDistribucion. */
    private final Map<String, CentroDistribucion> centros = new LinkedHashMap<>();

    /** Lista de todas las rutas registradas. */
    private final List<RutaLogistica> rutas = new ArrayList<>();

    /** Grafo de adyacencia: código → lista de [codigoVecino, tiempoHoras]. */
    private final Map<String, List<double[]>> adyacencia = new LinkedHashMap<>();

    // ════════════════════════════════════════════════════════════
    // Req. 17 — Crear centro de distribución
    // ════════════════════════════════════════════════════════════

    /**
     * Registra un nuevo centro de distribución en la red.
     *
     * @param request DTO con nombre, código y región del centro
     * @return el centro de distribución creado
     * @throws CiudadDuplicadaException si el código ya está registrado
     */
    public CentroDistribucion crearCentro(Dtos.CentroRequest request) {
        if (centros.containsKey(request.getCodigo())) {
            throw new CiudadDuplicadaException(
                "El centro con código '" + request.getCodigo() + "' ya existe."
            );
        }
        CentroDistribucion centro = new CentroDistribucion(
            request.getNombre(), request.getCodigo(), request.getRegion()
        );
        centros.put(request.getCodigo(), centro);
        adyacencia.put(request.getCodigo(), new ArrayList<>());
        return centro;
    }

    // ════════════════════════════════════════════════════════════
    // Req. 18 — Agregar ruta
    // ════════════════════════════════════════════════════════════

    /**
     * Agrega una ruta bidireccional entre dos centros de distribución.
     *
     * @param request DTO con códigos origen/destino y tiempo en horas
     * @return la ruta logística creada
     * @throws CiudadNoEncontradaException si algún código no existe
     */
    public RutaLogistica agregarRuta(Dtos.RutaRequest request) {
        validarCentro(request.getCodigoOrigen());
        validarCentro(request.getCodigoDestino());

        RutaLogistica ruta = new RutaLogistica(
            request.getCodigoOrigen(),
            request.getCodigoDestino(),
            request.getTiempoHoras()
        );
        rutas.add(ruta);

        // Grafo no dirigido
        adyacencia.get(request.getCodigoOrigen())
            .add(new double[]{indexDe(request.getCodigoDestino()), request.getTiempoHoras()});
        adyacencia.get(request.getCodigoDestino())
            .add(new double[]{indexDe(request.getCodigoOrigen()), request.getTiempoHoras()});

        return ruta;
    }

    // ════════════════════════════════════════════════════════════
    // Req. 19 — Ruta óptima (Dijkstra)
    // ════════════════════════════════════════════════════════════

    /**
     * Encuentra la ruta óptima (menor tiempo) entre dos centros usando Dijkstra.
     *
     * @param desde código del centro de origen
     * @param hasta código del centro de destino
     * @return DTO con la ruta, tiempo total y mensaje
     * @throws CiudadNoEncontradaException si algún código no existe
     */
    public Dtos.RutaOptimaResponse rutaOptima(String desde, String hasta) {
        validarCentro(desde);
        validarCentro(hasta);

        List<String> codigos = new ArrayList<>(centros.keySet());
        int n = codigos.size();
        double[] dist = new double[n];
        int[] previo = new int[n];
        Arrays.fill(dist, Double.MAX_VALUE);
        Arrays.fill(previo, -1);
        dist[codigos.indexOf(desde)] = 0;

        PriorityQueue<double[]> pq = new PriorityQueue<>(Comparator.comparingDouble(a -> a[0]));
        pq.offer(new double[]{0, codigos.indexOf(desde)});

        boolean[] procesado = new boolean[n];

        while (!pq.isEmpty()) {
            double[] actual = pq.poll();
            int u = (int) actual[1];

            if (procesado[u]) continue;
            procesado[u] = true;

            String codigoU = codigos.get(u);
            for (double[] vecino : adyacencia.getOrDefault(codigoU, Collections.emptyList())) {
                int v = (int) vecino[0];
                double peso = vecino[1];
                if (dist[u] + peso < dist[v]) {
                    dist[v] = dist[u] + peso;
                    previo[v] = u;
                    pq.offer(new double[]{dist[v], v});
                }
            }
        }

        int idxDestino = codigos.indexOf(hasta);
        if (dist[idxDestino] == Double.MAX_VALUE) {
            return new Dtos.RutaOptimaResponse(desde, hasta, Collections.emptyList(), 0,
                "Sin ruta disponible entre " + desde + " y " + hasta);
        }

        // Reconstruir ruta
        LinkedList<String> ruta = new LinkedList<>();
        for (int at = idxDestino; at != -1; at = previo[at]) {
            ruta.addFirst(codigos.get(at));
        }

        return new Dtos.RutaOptimaResponse(desde, hasta, new ArrayList<>(ruta),
            dist[idxDestino], "Ruta óptima encontrada: " + dist[idxDestino] + " horas");
    }

    // ════════════════════════════════════════════════════════════
    // Req. 20 — Cobertura BFS
    // ════════════════════════════════════════════════════════════

    /**
     * Retorna todos los centros alcanzables desde un punto de origen usando BFS.
     *
     * @param desde código del centro de origen
     * @return lista de códigos de centros alcanzables
     * @throws CiudadNoEncontradaException si el código no existe
     */
    public List<String> cobertura(String desde) {
        validarCentro(desde);

        List<String> visitados = new ArrayList<>();
        Set<String> vistos = new LinkedHashSet<>();
        Queue<String> cola = new LinkedList<>();

        cola.offer(desde);
        vistos.add(desde);

        while (!cola.isEmpty()) {
            String actual = cola.poll();
            visitados.add(actual);

            for (double[] vecino : adyacencia.getOrDefault(actual, Collections.emptyList())) {
                List<String> codigos = new ArrayList<>(centros.keySet());
                String codigoVecino = codigos.get((int) vecino[0]);
                if (!vistos.contains(codigoVecino)) {
                    vistos.add(codigoVecino);
                    cola.offer(codigoVecino);
                }
            }
        }

        return visitados;
    }

    // ════════════════════════════════════════════════════════════
    // Req. 21 — Centro crítico (hub principal)
    // ════════════════════════════════════════════════════════════

    /**
     * Identifica el centro de distribución con mayor grado de conexión (hub principal).
     *
     * @return mapa con el código del hub y su grado de conexión
     */
    public Map<String, Object> centroCritico() {
        String hub = null;
        int maxGrado = -1;

        for (Map.Entry<String, List<double[]>> entry : adyacencia.entrySet()) {
            int grado = entry.getValue().size();
            if (grado > maxGrado) {
                maxGrado = grado;
                hub = entry.getKey();
            }
        }

        Map<String, Object> resultado = new LinkedHashMap<>();
        resultado.put("centroCritico", hub);
        resultado.put("gradoConexion", maxGrado);
        if (hub != null && centros.containsKey(hub)) {
            resultado.put("nombre", centros.get(hub).getNombre());
            resultado.put("region", centros.get(hub).getRegion());
        }
        return resultado;
    }

    // ════════════════════════════════════════════════════════════
    // Req. 22 — Análisis completo de la red
    // ════════════════════════════════════════════════════════════

    /**
     * Retorna un análisis completo de la red logística:
     * total de centros, total de rutas, si es conexa y el hub principal.
     *
     * @return DTO con el análisis de la red
     */
    public Dtos.AnalisisRedResponse analisis() {
        int totalCentros = centros.size();
        int totalRutas = rutas.size();
        boolean conexo = esConexo();

        String hub = null;
        int maxGrado = -1;
        for (Map.Entry<String, List<double[]>> e : adyacencia.entrySet()) {
            if (e.getValue().size() > maxGrado) {
                maxGrado = e.getValue().size();
                hub = e.getKey();
            }
        }

        return new Dtos.AnalisisRedResponse(totalCentros, totalRutas, conexo, hub, maxGrado);
    }

    // ════════════════════════════════════════════════════════════
    // Utilidades internas
    // ════════════════════════════════════════════════════════════

    /**
     * Verifica si la red logística es completamente conexa mediante BFS.
     *
     * @return {@code true} si todos los centros son alcanzables entre sí
     */
    private boolean esConexo() {
        if (centros.isEmpty()) return true;
        String inicio = centros.keySet().iterator().next();
        List<String> alcanzables = cobertura(inicio);
        return alcanzables.size() == centros.size();
    }

    /**
     * Obtiene el índice numérico de un centro en la lista de códigos.
     *
     * @param codigo código del centro
     * @return índice en la lista de centros
     */
    private int indexDe(String codigo) {
        return new ArrayList<>(centros.keySet()).indexOf(codigo);
    }

    /**
     * Valida que un código de centro exista en la red.
     *
     * @param codigo código a validar
     * @throws CiudadNoEncontradaException si el código no existe
     */
    private void validarCentro(String codigo) {
        if (!centros.containsKey(codigo)) {
            throw new CiudadNoEncontradaException(
                "El centro con código '" + codigo + "' no existe en la red."
            );
        }
    }
}
