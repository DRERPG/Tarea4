package gt.umg.prog3.tarea4;

import gt.umg.prog3.tarea4.dto.Dtos;
import gt.umg.prog3.tarea4.exception.CiudadDuplicadaException;
import gt.umg.prog3.tarea4.exception.CiudadNoEncontradaException;
import gt.umg.prog3.tarea4.model.CentroDistribucion;
import gt.umg.prog3.tarea4.service.RedLogisticaService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests de integración para el Ejercicio 4: API de Análisis de Red Logística.
 *
 * <p>Verifica el flujo completo de creación de centros, rutas y análisis
 * de la red de distribución logística.</p>
 *
 * @author Programación III
 * @version 1.0
 */
class RedLogisticaTest {

    /** Servicio de red logística bajo prueba. */
    private RedLogisticaService redService;

    /**
     * Inicializa el servicio y carga una red de prueba antes de cada test.
     */
    @BeforeEach
    void setUp() {
        redService = new RedLogisticaService();

        // Crear centros de distribución
        redService.crearCentro(new Dtos.CentroRequest("Centro Norte", "CN01", "Norte"));
        redService.crearCentro(new Dtos.CentroRequest("Centro Sur",  "CS01", "Sur"));
        redService.crearCentro(new Dtos.CentroRequest("Centro Este", "CE01", "Este"));
        redService.crearCentro(new Dtos.CentroRequest("Centro Oeste","CO01", "Oeste"));
        redService.crearCentro(new Dtos.CentroRequest("Hub Central", "HC01", "Central"));

        // Crear rutas (tiempo en horas)
        redService.agregarRuta(new Dtos.RutaRequest("CN01", "HC01", 2.5));
        redService.agregarRuta(new Dtos.RutaRequest("CS01", "HC01", 3.0));
        redService.agregarRuta(new Dtos.RutaRequest("CE01", "HC01", 1.5));
        redService.agregarRuta(new Dtos.RutaRequest("CO01", "HC01", 2.0));
        redService.agregarRuta(new Dtos.RutaRequest("CN01", "CE01", 4.0));
    }

    // ────────────────────────────────────────────────────────────
    // Test 1 — Crear centro duplicado debe fallar
    // ────────────────────────────────────────────────────────────

    /**
     * Verificar que crear un centro con código duplicado lanza excepción.
     */
    @Test
    @DisplayName("Crear centro duplicado debe lanzar CiudadDuplicadaException")
    void testCrearCentroDuplicado() {
        assertThrows(CiudadDuplicadaException.class,
            () -> redService.crearCentro(new Dtos.CentroRequest("Otro Norte", "CN01", "Norte")),
            "Debe lanzar excepción al crear centro con código duplicado.");
    }

    // ────────────────────────────────────────────────────────────
    // Test 2 — Ruta óptima existente
    // ────────────────────────────────────────────────────────────

    /**
     * La ruta óptima CN01→CS01 debe pasar por HC01 con tiempo 5.5 horas.
     */
    @Test
    @DisplayName("Ruta óptima CN01-CS01 debe pasar por HC01 con 5.5 horas")
    void testRutaOptima() {
        Dtos.RutaOptimaResponse resp = redService.rutaOptima("CN01", "CS01");
        assertEquals(5.5, resp.getTiempoTotalHoras(), 0.001,
            "La ruta CN01→HC01→CS01 debe tomar 5.5 horas.");
        assertTrue(resp.getRuta().contains("HC01"),
            "La ruta óptima debe pasar por el Hub Central.");
    }

    // ────────────────────────────────────────────────────────────
    // Test 3 — Cobertura BFS
    // ────────────────────────────────────────────────────────────

    /**
     * Desde HC01 (hub) deben ser alcanzables todos los centros.
     */
    @Test
    @DisplayName("Desde HC01 deben alcanzarse todos los centros")
    void testCoberturaDesdeHub() {
        List<String> alcanzables = redService.cobertura("HC01");
        assertEquals(5, alcanzables.size(),
            "Desde el Hub Central deben ser alcanzables los 5 centros.");
    }

    // ────────────────────────────────────────────────────────────
    // Test 4 — Centro crítico
    // ────────────────────────────────────────────────────────────

    /**
     * HC01 debe ser el hub principal por tener mayor grado de conexión.
     */
    @Test
    @DisplayName("HC01 debe ser el centro crítico con mayor conectividad")
    void testCentroCritico() {
        var resultado = redService.centroCritico();
        assertEquals("HC01", resultado.get("centroCritico"),
            "HC01 debe ser identificado como el hub principal.");
    }

    // ────────────────────────────────────────────────────────────
    // Test 5 — Análisis completo de la red
    // ────────────────────────────────────────────────────────────

    /**
     * El análisis debe mostrar 5 centros, 5 rutas, red conexa y hub HC01.
     */
    @Test
    @DisplayName("Análisis de red debe retornar métricas correctas")
    void testAnalisisRed() {
        Dtos.AnalisisRedResponse resp = redService.analisis();
        assertEquals(5, resp.getTotalCentros(),
            "Deben existir 5 centros de distribución.");
        assertEquals(5, resp.getTotalRutas(),
            "Deben existir 5 rutas registradas.");
        assertTrue(resp.isEsConexo(),
            "La red debe ser completamente conexa.");
        assertEquals("HC01", resp.getCentroMasConectado(),
            "HC01 debe ser el centro más conectado.");
    }

    // ────────────────────────────────────────────────────────────
    // Test 6 — Ruta con código inexistente
    // ────────────────────────────────────────────────────────────

    /**
     * Buscar ruta con código inexistente debe lanzar CiudadNoEncontradaException.
     */
    @Test
    @DisplayName("Ruta con código inexistente debe lanzar CiudadNoEncontradaException")
    void testRutaCodigoInexistente() {
        assertThrows(CiudadNoEncontradaException.class,
            () -> redService.rutaOptima("XX99", "CS01"),
            "Debe lanzar excepción si el código de origen no existe.");
    }

    // ────────────────────────────────────────────────────────────
    // Test 7 — Centro creado correctamente
    // ────────────────────────────────────────────────────────────

    /**
     * Crear un centro nuevo debe retornar el objeto con los datos correctos.
     */
    @Test
    @DisplayName("Crear centro debe retornar el objeto con datos correctos")
    void testCrearCentroCorrectamente() {
        CentroDistribucion nuevo = redService.crearCentro(
            new Dtos.CentroRequest("Centro Nuevo", "CX99", "Región X")
        );
        assertEquals("CX99", nuevo.getCodigo());
        assertEquals("Centro Nuevo", nuevo.getNombre());
        assertEquals("Región X", nuevo.getRegion());
    }
}
