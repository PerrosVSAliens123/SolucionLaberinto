package solucionlaberinto1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;
import java.util.TreeMap;
import java.util.LinkedList;

public class Grafo {

    private Vertices vertices;
    private Map<Integer, List<Arcos>> adyacencia;

    private int inicio;
    private int destino;

    private List<Integer> ordenVisitaDFS;
    private List<Integer> caminoDFS;
    private Map<Integer, Integer> predecesoresDFS;
    private boolean solucionDFS;

    private List<Integer> ordenVisitaBFS;
    private List<Integer> caminoBFS;
    private Map<Integer, Integer> predecesoresBFS;
    private boolean solucionBFS;

    private List<Integer> ordenVisitaDijkstra;
    private List<Integer> caminoDijkstra;
    private Map<Integer, Integer> distancias;
    private Map<Integer, Integer> predecesoresDijkstra;
    private boolean solucionDijkstra;
    // Resultados para visualizacion
    private List<Integer> ultimoCamino;
    private boolean ultimaSolucion;

    // Informacion original del laberinto
    private char[][] matrizOriginal;
    private int filaEntrada;
    private int columnaEntrada;
    private int filaSalida;
    private int columnaSalida;

    public Grafo() {

        vertices = new Vertices();
        adyacencia = new TreeMap<>();

        ordenVisitaDFS = new ArrayList<>();
        caminoDFS = new ArrayList<>();
        predecesoresDFS = new TreeMap<>();
        solucionDFS = false;

        ordenVisitaBFS = new ArrayList<>();
        caminoBFS = new ArrayList<>();
        predecesoresBFS = new TreeMap<>();
        solucionBFS = false;

        ordenVisitaDijkstra = new ArrayList<>();
        caminoDijkstra = new ArrayList<>();
        distancias = new TreeMap<>();
        predecesoresDijkstra = new TreeMap<>();
        solucionDijkstra = false;
        ultimoCamino = new ArrayList<>();
        ultimaSolucion = false;

        matrizOriginal = null;
    }

    public void agregarVertice(int id, int fila, int columna) {

        Vertice vertice = new Vertice(id, fila, columna);

        vertices.agregar(vertice);
        adyacencia.putIfAbsent(id, new ArrayList<>());
    }

    public void agregarArista(int origen, int destino) {

        Vertice verticeOrigen = vertices.obtener(origen);
        Vertice verticeDestino = vertices.obtener(destino);

        if (verticeOrigen == null || verticeDestino == null) {
            return;
        }

        agregarArco(origen, destino);
        agregarArco(destino, origen);
    }

    private void agregarArco(int origen, int destino) {

        Vertice v1 = vertices.obtener(origen);
        Vertice v2 = vertices.obtener(destino);

        for (Arcos arco : adyacencia.get(origen)) {
            if (arco.getDestino().getId() == destino) {
                return;
            }
        }

        adyacencia.get(origen).add(new Arcos(v1, v2));
    }

    public void establecerInicioDestino(int inicio, int destino) {
        this.inicio = inicio;
        this.destino = destino;
    }

    public Vertices getVertices() {
        return vertices;
    }

    public void construirDesdeLaberinto(Laberinto laberinto) {

        char[][] matriz = laberinto.getMatriz();

        int filas = laberinto.getFilas();
        int columnas = laberinto.getColumnas();

        int[][] ids = new int[filas][columnas];
// Guardar una copia de la matriz original
        matrizOriginal = new char[filas][columnas];

        for (int f = 0; f < filas; f++) {
            System.arraycopy(matriz[f], 0, matrizOriginal[f], 0, columnas);
        }

// Guardar coordenadas de entrada y salida
        filaEntrada = laberinto.getFilaEntrada();
        columnaEntrada = laberinto.getColumnaEntrada();

        filaSalida = laberinto.getFilaSalida();
        columnaSalida = laberinto.getColumnaSalida();
        int siguienteId = 0;

        for (int fila = 0; fila < filas; fila++) {
            for (int columna = 0; columna < columnas; columna++) {

                if (esTransitable(matriz[fila][columna])) {

                    ids[fila][columna] = siguienteId;

                    agregarVertice(siguienteId, fila, columna);

                    siguienteId++;

                } else {
                    ids[fila][columna] = -1;
                }
            }
        }

        for (int fila = 0; fila < filas; fila++) {
            for (int columna = 0; columna < columnas; columna++) {

                if (ids[fila][columna] == -1) {
                    continue;
                }

                if (fila + 1 < filas && ids[fila + 1][columna] != -1) {
                    agregarArista(
                            ids[fila][columna],
                            ids[fila + 1][columna]
                    );
                }

                if (columna + 1 < columnas && ids[fila][columna + 1] != -1) {
                    agregarArista(
                            ids[fila][columna],
                            ids[fila][columna + 1]
                    );
                }
            }
        }

        int inicio = ids[laberinto.getFilaEntrada()]
                [laberinto.getColumnaEntrada()];

        int destino = ids[laberinto.getFilaSalida()]
                [laberinto.getColumnaSalida()];

        establecerInicioDestino(inicio, destino);
    }
    // GUARDAR ULTIMO RESULTADO
    private void guardarUltimoResultado(
            List<Integer> camino, boolean solucion) {

        ultimoCamino = new ArrayList<>(camino);
        ultimaSolucion = solucion;
    }
    private boolean esTransitable(char caracter) {
        return caracter == ' ' || caracter == '#';
    }

    // Listas de adyacencia: cada vertice almacena sus arcos hacia sus vecinos.

    public void mostrarGrafo() {

        for (int id : adyacencia.keySet()) {

            System.out.print(id + " -> ");

            List<Integer> vecinos = new ArrayList<>();

            for (Arcos arco : adyacencia.get(id)) {
                vecinos.add(arco.getDestino().getId());
            }

            System.out.println(vecinos);
        }
    }

    private List<Integer> obtenerVecinosOrdenados(int nodoActual) {

        List<Arcos> arcos = adyacencia.get(nodoActual);

        List<Integer> vecinos = new ArrayList<>();

        for (Arcos arco : arcos) {
            vecinos.add(arco.getDestino().getId());
        }

        Vertice actual = vertices.obtener(nodoActual);

        vecinos.sort((a, b) -> {

            Vertice v1 = vertices.obtener(a);
            Vertice v2 = vertices.obtener(b);

            int ordenA = obtenerDireccion(actual, v1);
            int ordenB = obtenerDireccion(actual, v2);

            if (ordenA != ordenB) {
                return Integer.compare(ordenA, ordenB);
            }

            return Integer.compare(a, b);
        });

        return vecinos;
    }

    private int obtenerDireccion(Vertice actual, Vertice vecino) {

        int df = vecino.getFila() - actual.getFila();
        int dc = vecino.getColumna() - actual.getColumna();

        if (df == -1 && dc == 0) return 1;
        if (df == 0 && dc == 1) return 2;
        if (df == 1 && dc == 0) return 3;
        if (df == 0 && dc == -1) return 4;

        return 5;
    }

    public List<Integer> DFS() {

        ordenVisitaDFS.clear();
        caminoDFS.clear();
        predecesoresDFS.clear();
        solucionDFS = false;

        Set<Integer> visitados = new HashSet<>();

        solucionDFS = buscarDFS(inicio, visitados);

        if (solucionDFS) {
            caminoDFS = reconstruirCamino(predecesoresDFS);
        }

        guardarUltimoResultado(caminoDFS, solucionDFS);

        return new ArrayList<>(caminoDFS);
    }

    private boolean buscarDFS(int actual, Set<Integer> visitados) {

        visitados.add(actual);
        ordenVisitaDFS.add(actual);

        if (actual == destino) {
            return true;
        }

        for (int vecino : obtenerVecinosOrdenados(actual)) {

            if (!visitados.contains(vecino)) {

                predecesoresDFS.put(vecino, actual);

                if (buscarDFS(vecino, visitados)) {
                    return true;
                }
            }
        }

        return false;
    }

    public List<Integer> BFS() {

        ordenVisitaBFS.clear();
        caminoBFS.clear();
        predecesoresBFS.clear();
        solucionBFS = false;

        Queue<Integer> cola = new LinkedList<>();
        Set<Integer> visitados = new HashSet<>();

        cola.add(inicio);
        visitados.add(inicio);

        while (!cola.isEmpty()) {

            int actual = cola.poll();

            ordenVisitaBFS.add(actual);

            if (actual == destino) {
                solucionBFS = true;
                break;
            }

            for (int vecino : obtenerVecinosOrdenados(actual)) {

                if (!visitados.contains(vecino)) {

                    visitados.add(vecino);
                    predecesoresBFS.put(vecino, actual);
                    cola.add(vecino);
                }
            }
        }

        if (solucionBFS) {
            caminoBFS = reconstruirCamino(predecesoresBFS);
        }

        return new ArrayList<>(caminoBFS);
    }

    public List<Integer> caminoMasCorto() {

        ordenVisitaDijkstra.clear();
        caminoDijkstra.clear();
        distancias.clear();
        predecesoresDijkstra.clear();
        solucionDijkstra = false;

        for (int nodo : adyacencia.keySet()) {
            distancias.put(nodo, Integer.MAX_VALUE);
        }

        distancias.put(inicio, 0);

        PriorityQueue<NodoConDistancia> cola = new PriorityQueue<>(
                (a, b) -> {
                    int comparacion = Integer.compare(a.distancia, b.distancia);

                    if (comparacion == 0) {
                        return Integer.compare(a.nodo, b.nodo);
                    }

                    return comparacion;
                }
        );

        cola.add(new NodoConDistancia(inicio, 0));

        Set<Integer> procesados = new HashSet<>();

        while (!cola.isEmpty()) {

            NodoConDistancia elemento = cola.poll();

            int actual = elemento.nodo;

            if (elemento.distancia != distancias.get(actual)) {
                continue;
            }

            if (procesados.contains(actual)) {
                continue;
            }

            procesados.add(actual);
            ordenVisitaDijkstra.add(actual);

            if (actual == destino) {
                solucionDijkstra = true;
                break;
            }

            for (int vecino : obtenerVecinosOrdenados(actual)) {

                if (procesados.contains(vecino)) {
                    continue;
                }

                int nuevaDistancia = distancias.get(actual) + 1;

                if (nuevaDistancia < distancias.get(vecino)) {

                    distancias.put(vecino, nuevaDistancia);
                    predecesoresDijkstra.put(vecino, actual);

                    cola.add(new NodoConDistancia(vecino, nuevaDistancia));
                }
            }
        }

        if (solucionDijkstra) {
            caminoDijkstra = reconstruirCamino(predecesoresDijkstra);
        }

// Guardar el ultimo resultado
        guardarUltimoResultado(caminoDijkstra, solucionDijkstra);

        return new ArrayList<>(caminoDijkstra);
    }

    private List<Integer> reconstruirCamino(
            Map<Integer, Integer> predecesores) {

        List<Integer> camino = new ArrayList<>();

        int actual = destino;

        camino.add(actual);

        while (actual != inicio) {

            Integer anterior = predecesores.get(actual);

            if (anterior == null) {
                return new ArrayList<>();
            }

            actual = anterior;
            camino.add(actual);
        }

        Collections.reverse(camino);

        return camino;
    }

    public List<Integer> getOrdenVisitaDFS() {
        return new ArrayList<>(ordenVisitaDFS);
    }

    public List<Integer> getCaminoDFS() {
        return new ArrayList<>(caminoDFS);
    }

    public Map<Integer, Integer> getPredecesoresDFS() {
        return new TreeMap<>(predecesoresDFS);
    }

    public boolean existeSolucionDFS() {
        return solucionDFS;
    }

    public List<Integer> getOrdenVisitaBFS() {
        return new ArrayList<>(ordenVisitaBFS);
    }

    public List<Integer> getCaminoBFS() {
        return new ArrayList<>(caminoBFS);
    }

    public Map<Integer, Integer> getPredecesoresBFS() {
        return new TreeMap<>(predecesoresBFS);
    }

    public boolean existeSolucionBFS() {
        return solucionBFS;
    }

    public List<Integer> getOrdenVisitaDijkstra() {
        return new ArrayList<>(ordenVisitaDijkstra);
    }

    public List<Integer> getCaminoDijkstra() {
        return new ArrayList<>(caminoDijkstra);
    }

    public Map<Integer, Integer> getDistancias() {
        return new TreeMap<>(distancias);
    }

    public Map<Integer, Integer> getPredecesoresDijkstra() {
        return new TreeMap<>(predecesoresDijkstra);
    }

    public boolean existeSolucionDijkstra() {
        return solucionDijkstra;
    }
    // MOSTRAR LABERINTO CON LOS VERTICES VISITADOS
    public void despliegaLaberinto(List<Integer> ordenVisita) {

        if (matrizOriginal == null) {
            System.out.println("Error: No hay laberinto cargado.");
            return;
        }

        Set<Integer> visitados = new HashSet<>();
        Integer actual = null;

        if (ordenVisita != null) {

            for (Integer nodo : ordenVisita) {

                if (nodo != null && vertices.obtener(nodo) != null) {
                    visitados.add(nodo);
                    actual = nodo;
                }
            }
        }

        System.out.println("\n========== LABERINTO ==========");

        mostrarLeyenda();

        List<Integer> camino = ultimaSolucion
                ? ultimoCamino
                : Collections.emptyList();

        dibujarLaberinto(visitados, actual, camino);

        System.out.println("\nVertices visitados: " + visitados.size());

        if (actual != null) {
            System.out.println("Ultimo vertice visitado: " + actual);
        }

        if (ultimaSolucion) {
            System.out.println("Solucion encontrada.");
            System.out.println("Camino final: " + ultimoCamino);
            System.out.println("Movimientos: "
                    + Math.max(0, ultimoCamino.size() - 1));
        } else {
            System.out.println("No se encontro una solucion.");
        }
    }
    // MOSTRAR LEYENDA
    private void mostrarLeyenda() {

        System.out.println("\nLEYENDA:");
        System.out.println("S = Entrada");
        System.out.println("E = Salida");
        System.out.println("B = Entrada y salida");
        System.out.println(". = Vertice visitado");
        System.out.println("@ = Ultimo vertice visitado");
        System.out.println("* = Camino final");
        System.out.println("Los demas caracteres conservan su valor original.");
    }
    // DIBUJAR LABERINTO
    private void dibujarLaberinto(
            Set<Integer> visitados,
            Integer actual,
            List<Integer> camino) {

        int filas = matrizOriginal.length;
        int columnas = matrizOriginal[0].length;

        // Crear copia para no modificar el laberinto original
        char[][] tablero = new char[filas][columnas];

        for (int f = 0; f < filas; f++) {
            System.arraycopy(matrizOriginal[f], 0, tablero[f], 0, columnas);
        }

        // Marcar vertices visitados
        for (int nodo : visitados) {
            marcarVertice(tablero, nodo, '.');
        }

        // Marcar camino final
        if (camino != null) {
            for (int nodo : camino) {
                marcarVertice(tablero, nodo, '*');
            }
        }

        // Marcar ultimo vertice visitado
        if (actual != null) {
            marcarVertice(tablero, actual, '@');
        }

        // Marcar entrada y salida
        if (filaEntrada == filaSalida
                && columnaEntrada == columnaSalida) {

            tablero[filaEntrada][columnaEntrada] = 'B';

        } else {

            tablero[filaEntrada][columnaEntrada] = 'S';
            tablero[filaSalida][columnaSalida] = 'E';
        }

        // Imprimir laberinto
        for (int f = 0; f < filas; f++) {

            for (int c = 0; c < columnas; c++) {
                System.out.print(tablero[f][c]);
            }

            System.out.println();
        }
    }
    // MARCAR UN VERTICE EN LA MATRIZ
    private void marcarVertice(
            char[][] tablero, int id, char simbolo) {

        Vertice vertice = vertices.obtener(id);

        if (vertice == null) {
            return;
        }

        int fila = vertice.getFila();
        int columna = vertice.getColumna();

        if (fila < 0 || fila >= tablero.length
                || columna < 0 || columna >= tablero[0].length) {
            return;
        }

        // No sobrescribir entrada ni salida
        if ((fila == filaEntrada && columna == columnaEntrada)
                || (fila == filaSalida && columna == columnaSalida)) {
            return;
        }

        tablero[fila][columna] = simbolo;
    }
    // MOSTRAR LABERINTO CON CAMINO SIN ANIMACION
    public void mostrarLaberintoConCamino(List<Integer> camino) {

        if (matrizOriginal == null) {
            System.out.println("Error: No hay laberinto cargado.");
            return;
        }

        System.out.println("\nLaberinto con camino final:");

        mostrarLeyenda();

        dibujarLaberinto(
                Collections.emptySet(),
                null,
                camino
        );
    }
    
    private static class NodoConDistancia {

        private int nodo;
        private int distancia;

        public NodoConDistancia(int nodo, int distancia) {
            this.nodo = nodo;
            this.distancia = distancia;
        }
    }
}