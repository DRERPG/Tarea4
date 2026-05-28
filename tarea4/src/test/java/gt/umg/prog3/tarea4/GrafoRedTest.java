package gt.umg.prog3.tarea4;

import gt.umg.prog3.tarea4.model.GrafoRed;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para el Ejercicio 1: Construcción e Inspección del Grafo.
 *
 * <p>Verifica la creación correcta del grafo de ciudades guatemaltecas,
 * la validación de duplicados y las propiedades básicas del grafo.</p>
 *
 * @author Programación III
 * @version 1.0
 */
class GrafoRedTest {

    /** Grafo bajo prueba. */
    private GrafoRed grafo;

    /**
     * Inicializa el grafo con los datos del Ejercicio 1 antes de cada prueba.
     */
    @BeforeEach
    void setUp() {
        grafo = new GrafoRed();

        grafo.agregarCiudad("Guatemala");
        grafo.agregarCiudad("Antigua");
        grafo.agregarCiudad("Chimaltenango");
        grafo.agregarCiudad("Escuintla");
        grafo.agregarCiudad("Amatitlán");
        grafo.agregarCiudad("Cobán"); // ciudad aislada

        grafo.agregarCarretera("Guatemala", "Antigua", 45);
        grafo.agregarCarretera("Guatemala", "Chimaltenango", 54);
        grafo.agregarCarretera("Chimaltenango", "Antigua", 20);
        grafo.agregarCarretera("Guatemala", "Escuintla", 60);
        grafo.agregarCarretera("Escuintla", "Antigua", 52);
        grafo.agregarCarretera("Guatemala", "Amatitlán", 28);
        grafo.agregarCarretera("Amatitlán", "Escuintla", 38);
    }

    /**
     * Req. 5 — Verifica que el grafo tiene exactamente 6 ciudades.
     */
    @Test
    @DisplayName("El grafo debe tener exactamente 6 ciudades")
    void testTotalCiudades() {
        assertEquals(6, grafo.totalCiudades(),
            "El grafo debe contener exactamente 6 ciudades.");
    }

    /**
     * Req. 5 — Verifica que el grafo tiene exactamente 7 aristas.
     */
    @Test
    @DisplayName("El grafo debe tener exactamente 7 aristas")
    void testTotalAristas() {
        assertEquals(7, grafo.totalAristas(),
            "El grafo debe contener exactamente 7 carreteras (aristas).");
    }

    /**
     * Req. 4 — Verifica que agregar una ciudad duplicada lanza excepción.
     */
    @Test
    @DisplayName("Agregar ciudad duplicada debe lanzar IllegalArgumentException")
    void testCiudadDuplicadaLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
            () -> grafo.agregarCiudad("Guatemala"),
            "Debe lanzar excepción al intentar agregar una ciudad duplicada.");
    }

    /**
     * Verifica que Guatemala tiene 4 vecinos directos.
     */
    @Test
    @DisplayName("Guatemala debe tener 4 vecinos directos")
    void testVecinosGuatemala() {
        assertEquals(4, grafo.obtenerVecinos("Guatemala").size(),
            "Guatemala debe conectarse con 4 ciudades.");
    }

    /**
     * Verifica que Cobán no tiene vecinos (ciudad aislada).
     */
    @Test
    @DisplayName("Cobán debe ser una ciudad aislada sin vecinos")
    void testCobanAislada() {
        assertEquals(0, grafo.obtenerVecinos("Cobán").size(),
            "Cobán debe ser una ciudad aislada sin conexiones.");
    }

    /**
     * Verifica que existeCiudad funciona correctamente.
     */
    @Test
    @DisplayName("existeCiudad debe retornar true para ciudades existentes")
    void testExisteCiudad() {
        assertTrue(grafo.existeCiudad("Antigua"));
        assertFalse(grafo.existeCiudad("Xela"));
    }
}
