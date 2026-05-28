package gt.umg.prog3.tarea4;

import gt.umg.prog3.tarea4.dto.Dtos;
import gt.umg.prog3.tarea4.exception.CiudadNoEncontradaException;
import gt.umg.prog3.tarea4.service.GrafoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para el Ejercicio 2: Recorridos BFS y DFS.
 *
 * <p>Verifica el orden correcto de visita, manejo de ciudades inexistentes
 * y detección de componentes conexas.</p>
 *
 * @author Programación III
 * @version 1.0
 */
class RecorridoTest {

    /** Servicio de grafos bajo prueba. */
    private GrafoService grafoService;

    /**
     * Inicializa el servicio (y el grafo) antes de cada prueba.
     */
    @BeforeEach
    void setUp() {
        grafoService = new GrafoService();
    }

    // ────────────────────────────────────────────────────────────
    // Req. 11 — Tests BFS
    // ────────────────────────────────────────────────────────────

    /**
     * Req. 11 — BFS desde Guatemala debe comenzar con Guatemala.
     */
    @Test
    @DisplayName("BFS desde Guatemala debe iniciar en Guatemala")
    void testBfsIniciaCorrecto() {
        Dtos.RecorridoResponse resp = grafoService.bfs("Guatemala");
        assertEquals("Guatemala", resp.getOrdenVisita().get(0),
            "El primer nodo visitado en BFS debe ser Guatemala.");
    }

    /**
     * Req. 11 — BFS debe visitar todos los nodos de la componente conexa.
     */
    @Test
    @DisplayName("BFS desde Guatemala debe visitar 5 ciudades conectadas")
    void testBfsTotalCiudadesConectadas() {
        Dtos.RecorridoResponse resp = grafoService.bfs("Guatemala");
        // Guatemala, Antigua, Chimaltenango, Escuintla, Amatitlán (5 conectadas, Cobán aislada)
        assertEquals(5, resp.getTotalCiudadesVisitadas(),
            "BFS debe visitar las 5 ciudades conectadas a Guatemala.");
    }

    /**
     * Req. 11 — BFS debe visitar vecinos directos antes que vecinos de vecinos.
     */
    @Test
    @DisplayName("BFS debe respetar el orden por niveles")
    void testBfsOrdenPorNiveles() {
        Dtos.RecorridoResponse resp = grafoService.bfs("Guatemala");
        List<String> orden = resp.getOrdenVisita();

        // Los vecinos directos de Guatemala deben aparecer antes que Chimaltenango→Antigua
        int idxGuatemala = orden.indexOf("Guatemala");
        int idxAntigua   = orden.indexOf("Antigua");
        int idxChimal    = orden.indexOf("Chimaltenango");

        assertTrue(idxGuatemala < idxAntigua,
            "Guatemala debe visitarse antes que Antigua en BFS.");
        assertTrue(idxGuatemala < idxChimal,
            "Guatemala debe visitarse antes que Chimaltenango en BFS.");
    }

    /**
     * Req. 9 — BFS con ciudad inexistente debe lanzar excepción 404.
     */
    @Test
    @DisplayName("BFS con ciudad inexistente debe lanzar CiudadNoEncontradaException")
    void testBfsCiudadInexistente() {
        assertThrows(CiudadNoEncontradaException.class,
            () -> grafoService.bfs("Xela"),
            "Debe lanzar excepción si la ciudad de inicio no existe.");
    }

    // ────────────────────────────────────────────────────────────
    // Req. 11 — Tests DFS
    // ────────────────────────────────────────────────────────────

    /**
     * Req. 11 — DFS desde Guatemala debe comenzar con Guatemala.
     */
    @Test
    @DisplayName("DFS desde Guatemala debe iniciar en Guatemala")
    void testDfsIniciaCorrecto() {
        Dtos.RecorridoResponse resp = grafoService.dfs("Guatemala");
        assertEquals("Guatemala", resp.getOrdenVisita().get(0),
            "El primer nodo visitado en DFS debe ser Guatemala.");
    }

    /**
     * Req. 11 — DFS debe visitar todas las ciudades conectadas.
     */
    @Test
    @DisplayName("DFS desde Guatemala debe visitar 5 ciudades conectadas")
    void testDfsTotalCiudades() {
        Dtos.RecorridoResponse resp = grafoService.dfs("Guatemala");
        assertEquals(5, resp.getTotalCiudadesVisitadas(),
            "DFS debe visitar las 5 ciudades conectadas a Guatemala.");
    }

    /**
     * Req. 9 — DFS con ciudad inexistente debe lanzar excepción.
     */
    @Test
    @DisplayName("DFS con ciudad inexistente debe lanzar CiudadNoEncontradaException")
    void testDfsCiudadInexistente() {
        assertThrows(CiudadNoEncontradaException.class,
            () -> grafoService.dfs("PaisNoExiste"),
            "Debe lanzar excepción si la ciudad de inicio no existe.");
    }

    // ────────────────────────────────────────────────────────────
    // Req. 10 — Tests Componentes Conexas
    // ────────────────────────────────────────────────────────────

    /**
     * Req. 10 — El grafo con Cobán aislada debe tener 2 componentes conexas.
     */
    @Test
    @DisplayName("El grafo debe tener 2 componentes conexas (Cobán aislada)")
    void testComponentesConexas() {
        Dtos.ComponentesResponse resp = grafoService.componentesConexas();
        assertEquals(2, resp.getTotalComponentes(),
            "Debe haber 2 componentes: la red principal y Cobán aislada.");
    }
}
