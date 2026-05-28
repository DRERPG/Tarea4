package gt.umg.prog3.tarea4.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

/**
 * Contenedor de todos los DTOs utilizados en la Tarea 4.
 * Cada clase interna representa una respuesta o solicitud específica de los endpoints.
 *
 * @author Programación III
 * @version 1.0
 */
public class Dtos {

    // ────────────────────────────────────────────────────────────
    // Ejercicio 1 — Red de Ciudades
    // ────────────────────────────────────────────────────────────

    /**
     * DTO de respuesta para el grafo completo de ciudades (Ejercicio 1).
     */
    @Data @AllArgsConstructor @NoArgsConstructor
    public static class GrafoResponse {
        /** Mapa ciudad → lista de vecinos con distancias. */
        private Map<String, List<VecinoDto>> ciudades;
        /** Total de ciudades en el grafo. */
        private int totalCiudades;
        /** Total de carreteras en el grafo. */
        private int totalAristas;
    }

    /**
     * DTO que representa un vecino y la distancia hacia él.
     */
    @Data @AllArgsConstructor @NoArgsConstructor
    public static class VecinoDto {
        /** Nombre de la ciudad vecina. */
        private String ciudad;
        /** Distancia en kilómetros. */
        private int distanciaKm;
    }

    // ────────────────────────────────────────────────────────────
    // Ejercicio 2 — BFS / DFS
    // ────────────────────────────────────────────────────────────

    /**
     * DTO de respuesta para recorridos BFS y DFS (Ejercicio 2).
     */
    @Data @AllArgsConstructor @NoArgsConstructor
    public static class RecorridoResponse {
        /** Tipo de recorrido: "BFS" o "DFS". */
        private String tipoRecorrido;
        /** Ciudad desde la que inicia el recorrido. */
        private String ciudadInicio;
        /** Lista ordenada de ciudades visitadas. */
        private List<String> ordenVisita;
        /** Número total de ciudades visitadas. */
        private int totalCiudadesVisitadas;
    }

    /**
     * DTO de respuesta para el conteo de componentes conexas (Ejercicio 2).
     */
    @Data @AllArgsConstructor @NoArgsConstructor
    public static class ComponentesResponse {
        /** Total de componentes conexas encontradas. */
        private int totalComponentes;
        /** Lista de componentes, cada una con sus ciudades. */
        private List<List<String>> componentes;
    }

    // ────────────────────────────────────────────────────────────
    // Ejercicio 3 — Dijkstra
    // ────────────────────────────────────────────────────────────

    /**
     * DTO de respuesta para la ruta más corta (Ejercicio 3).
     */
    @Data @AllArgsConstructor @NoArgsConstructor
    public static class RutaCortaResponse {
        /** Ciudad de origen. */
        private String origen;
        /** Ciudad de destino. */
        private String destino;
        /** Secuencia de ciudades que forman la ruta más corta. */
        private List<String> ruta;
        /** Distancia total en kilómetros. */
        private int distanciaTotalKm;
        /** Mensaje indicando si existe o no ruta. */
        private String mensaje;
    }

    /**
     * DTO de respuesta para todas las distancias desde un origen (Ejercicio 3).
     */
    @Data @AllArgsConstructor @NoArgsConstructor
    public static class DistanciasResponse {
        /** Ciudad de origen del cálculo. */
        private String origen;
        /** Mapa ciudad → distancia mínima desde el origen. */
        private Map<String, String> distancias;
    }

    // ────────────────────────────────────────────────────────────
    // Ejercicio 4 — Red Logística
    // ────────────────────────────────────────────────────────────

    /**
     * DTO de solicitud para crear un centro de distribución (Ejercicio 4).
     */
    @Data @AllArgsConstructor @NoArgsConstructor
    public static class CentroRequest {
        /** Nombre del centro de distribución. */
        private String nombre;
        /** Código único del centro. */
        private String codigo;
        /** Región geográfica del centro. */
        private String region;
    }

    /**
     * DTO de solicitud para agregar una ruta logística (Ejercicio 4).
     */
    @Data @AllArgsConstructor @NoArgsConstructor
    public static class RutaRequest {
        /** Código del centro de origen. */
        private String codigoOrigen;
        /** Código del centro de destino. */
        private String codigoDestino;
        /** Tiempo estimado en horas. */
        private double tiempoHoras;
    }

    /**
     * DTO de respuesta para la ruta óptima logística (Ejercicio 4).
     */
    @Data @AllArgsConstructor @NoArgsConstructor
    public static class RutaOptimaResponse {
        /** Código de origen. */
        private String desde;
        /** Código de destino. */
        private String hasta;
        /** Secuencia de centros en la ruta óptima. */
        private List<String> ruta;
        /** Tiempo total en horas. */
        private double tiempoTotalHoras;
        /** Mensaje de estado. */
        private String mensaje;
    }

    /**
     * DTO de respuesta para el análisis completo de la red (Ejercicio 4).
     */
    @Data @AllArgsConstructor @NoArgsConstructor
    public static class AnalisisRedResponse {
        /** Total de centros de distribución. */
        private int totalCentros;
        /** Total de rutas registradas. */
        private int totalRutas;
        /** Indica si el grafo es completamente conexo. */
        private boolean esConexo;
        /** Centro con mayor número de conexiones (hub principal). */
        private String centroMasConectado;
        /** Grado de conexión del hub principal. */
        private int gradoConexion;
    }

    /**
     * DTO genérico de error para respuestas de excepción.
     */
    @Data @AllArgsConstructor @NoArgsConstructor
    public static class ErrorResponse {
        /** Código de estado HTTP. */
        private int status;
        /** Mensaje descriptivo del error. */
        private String mensaje;
    }
}
