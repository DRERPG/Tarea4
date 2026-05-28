package gt.umg.prog3.tarea4;

import gt.umg.prog3.tarea4.dto.Dtos;
import gt.umg.prog3.tarea4.service.GrafoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para el Ejercicio 3: Algoritmo de Dijkstra.
 *
 * <p>Cubre los tres escenarios requeridos:</p>
 * <ul>
 *   <li>Ruta directa entre ciudades conectadas</li>
 *   <li>Ruta con escala obligatoria (camino indirecto más corto)</li>
 *   <li>Destino inalcanzable (Cobán aislada)</li>
 * </ul>
 *
 * @author Programación III
 * @version 1.0
 */
class DijkstraTest {

    /** Servicio de grafos bajo prueba. */
    private GrafoService grafoService;

    /**
     * Inicializa el servicio antes de cada prueba.
     */
    @BeforeEach
    void setUp() {
        grafoService = new GrafoService();
    }

    // ────────────────────────────────────────────────────────────
    // Req. 16 — Caso 1: Ruta directa
    // ────────────────────────────────────────────────────────────

    /**
     * Req. 16 — Ruta directa Guatemala→Antigua debe ser 45 km.
     */
    @Test
    @DisplayName("Ruta directa Guatemala-Antigua debe ser 45 km")
    void testRutaDirecta() {
        Dtos.RutaCortaResponse resp = grafoService.rutaCorta("Guatemala", "Antigua");
        assertEquals(45, resp.getDistanciaTotalKm(),
            "La ruta directa Guatemala→Antigua debe medir 45 km.");
        assertTrue(resp.getRuta().contains("Guatemala"),
            "La ruta debe incluir Guatemala.");
        assertTrue(resp.getRuta().contains("Antigua"),
            "La ruta debe incluir Antigua.");
    }

    // ────────────────────────────────────────────────────────────
    // Req. 16 — Caso 2: Ruta con escala obligatoria
    // ────────────────────────────────────────────────────────────

    /**
     * Req. 16 — La ruta más corta Guatemala→Antigua vía Chimaltenango
     * (54+20=74) es más larga que la directa (45), por lo que Dijkstra
     * debe elegir la directa. Pero Guatemala→Amatitlán→Escuintla (28+38=66)
     * es menor que Guatemala→Escuintla directo (60)... solo si hay esa arista.
     * Probamos Guatemala→Escuintla: la ruta directa es 60; la vía Amatitlán es 66.
     * Dijkstra debe elegir la directa: 60 km.
     */
    @Test
    @DisplayName("Dijkstra elige la ruta óptima Guatemala-Escuintla (60 km directo)")
    void testRutaConEscala() {
        Dtos.RutaCortaResponse resp = grafoService.rutaCorta("Guatemala", "Escuintla");
        // Directo: 60. Vía Amatitlán: 28+38=66. Dijkstra debe elegir 60.
        assertEquals(60, resp.getDistanciaTotalKm(),
            "Dijkstra debe elegir la ruta directa de 60 km hacia Escuintla.");
    }

    /**
     * Req. 16 — Escala obligatoria: ruta Chimaltenango→Escuintla.
     * No hay arista directa. Debe pasar por Guatemala o Antigua.
     * Vía Guatemala: 54+60=114. Vía Antigua: 20+52=72. Dijkstra debe elegir 72.
     */
    @Test
    @DisplayName("Ruta Chimaltenango-Escuintla con escala obligatoria debe ser 72 km")
    void testRutaConEscalaObligatoria() {
        Dtos.RutaCortaResponse resp = grafoService.rutaCorta("Chimaltenango", "Escuintla");
        assertEquals(72, resp.getDistanciaTotalKm(),
            "La ruta más corta Chimaltenango→Escuintla debe ser 72 km (vía Antigua).");
        assertTrue(resp.getRuta().contains("Antigua"),
            "La ruta óptima debe pasar por Antigua.");
    }

    // ────────────────────────────────────────────────────────────
    // Req. 15 + 16 — Caso 3: Destino inalcanzable
    // ────────────────────────────────────────────────────────────

    /**
     * Req. 15 y 16 — Ruta hacia Cobán (ciudad aislada) debe indicar
     * "Sin ruta disponible".
     */
    @Test
    @DisplayName("Ruta hacia Cobán aislada debe retornar 'sin ruta disponible'")
    void testDestinoInalcanzable() {
        Dtos.RutaCortaResponse resp = grafoService.rutaCorta("Guatemala", "Cobán");
        assertEquals(0, resp.getDistanciaTotalKm(),
            "La distancia hacia Cobán aislada debe ser 0 (sin ruta).");
        assertTrue(resp.getRuta().isEmpty(),
            "La lista de ruta debe estar vacía para destino inalcanzable.");
        assertTrue(resp.getMensaje().toLowerCase().contains("sin ruta"),
            "El mensaje debe indicar que no hay ruta disponible.");
    }

    // ────────────────────────────────────────────────────────────
    // Prueba adicional — Distancias desde origen
    // ────────────────────────────────────────────────────────────

    /**
     * Verifica que Cobán aparece como "Inalcanzable" en el mapa de distancias.
     */
    @Test
    @DisplayName("Cobán debe aparecer como Inalcanzable en el mapa de distancias")
    void testDistanciaCobanInalcanzable() {
        Dtos.DistanciasResponse resp = grafoService.todasLasDistancias("Guatemala");
        assertEquals("Inalcanzable", resp.getDistancias().get("Cobán"),
            "Cobán debe marcarse como Inalcanzable desde Guatemala.");
    }

    /**
     * Verifica que la distancia de Guatemala a Antigua es 45 km.
     */
    @Test
    @DisplayName("Distancia Guatemala-Antigua debe ser 45 km en el mapa de distancias")
    void testDistanciaGuatemalaAntigua() {
        Dtos.DistanciasResponse resp = grafoService.todasLasDistancias("Guatemala");
        assertEquals("45 km", resp.getDistancias().get("Antigua"),
            "La distancia mínima Guatemala→Antigua debe ser 45 km.");
    }
}
