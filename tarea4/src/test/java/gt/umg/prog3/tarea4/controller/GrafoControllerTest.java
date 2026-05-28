/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package gt.umg.prog3.tarea4.controller;

import gt.umg.prog3.tarea4.dto.Dtos;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.springframework.http.ResponseEntity;

/**
 *
 * @author diego
 */
public class GrafoControllerTest {
    
    public GrafoControllerTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of getRedCiudades method, of class GrafoController.
     */
    @Test
    public void testGetRedCiudades() {
        System.out.println("getRedCiudades");
        GrafoController instance = null;
        ResponseEntity<Dtos.GrafoResponse> expResult = null;
        ResponseEntity<Dtos.GrafoResponse> result = instance.getRedCiudades();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of agregarCiudad method, of class GrafoController.
     */
    @Test
    public void testAgregarCiudad() {
        System.out.println("agregarCiudad");
        String nombre = "";
        GrafoController instance = null;
        ResponseEntity<String> expResult = null;
        ResponseEntity<String> result = instance.agregarCiudad(nombre);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of bfs method, of class GrafoController.
     */
    @Test
    public void testBfs() {
        System.out.println("bfs");
        String inicio = "";
        GrafoController instance = null;
        ResponseEntity<Dtos.RecorridoResponse> expResult = null;
        ResponseEntity<Dtos.RecorridoResponse> result = instance.bfs(inicio);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of dfs method, of class GrafoController.
     */
    @Test
    public void testDfs() {
        System.out.println("dfs");
        String inicio = "";
        GrafoController instance = null;
        ResponseEntity<Dtos.RecorridoResponse> expResult = null;
        ResponseEntity<Dtos.RecorridoResponse> result = instance.dfs(inicio);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of componentesConexas method, of class GrafoController.
     */
    @Test
    public void testComponentesConexas() {
        System.out.println("componentesConexas");
        GrafoController instance = null;
        ResponseEntity<Dtos.ComponentesResponse> expResult = null;
        ResponseEntity<Dtos.ComponentesResponse> result = instance.componentesConexas();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of rutaCorta method, of class GrafoController.
     */
    @Test
    public void testRutaCorta() {
        System.out.println("rutaCorta");
        String origen = "";
        String destino = "";
        GrafoController instance = null;
        ResponseEntity<Dtos.RutaCortaResponse> expResult = null;
        ResponseEntity<Dtos.RutaCortaResponse> result = instance.rutaCorta(origen, destino);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of distancias method, of class GrafoController.
     */
    @Test
    public void testDistancias() {
        System.out.println("distancias");
        String origen = "";
        GrafoController instance = null;
        ResponseEntity<Dtos.DistanciasResponse> expResult = null;
        ResponseEntity<Dtos.DistanciasResponse> result = instance.distancias(origen);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
