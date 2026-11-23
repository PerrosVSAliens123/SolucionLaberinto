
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
    // Lista de adyacencia del grafo
    private Map<Integer, List<Integer>> adyacencia;
    // Posicion de cada nodo dentro del laberinto
    private Map<Integer, Posicion> posiciones;
    // Nodo inicial y nodo destino
    private int inicio;
    private int destino;
    // Resultados de DFS
    private List<Integer> ordenVisitaDFS;
    private List<Integer> caminoDFS;
    private Map<Integer, Integer> predecesoresDFS;
    private boolean solucionDFS;
    // Resultados de BFS
    private List<Integer> ordenVisitaBFS;
    private List<Integer> caminoBFS;
    private Map<Integer, Integer> predecesoresBFS;
    private boolean solucionBFS;
    // Resultados de Dijkstra
    private List<Integer> ordenVisitaDijkstra;
    private List<Integer> caminoDijkstra;
    private Map<Integer, Integer> distancias;
    private Map<Integer, Integer> predecesoresDijkstra;
    private boolean solucionDijkstra;

    // Constructor
    public Grafo() {
        adyacencia = new TreeMap<>();
        posiciones = new TreeMap<>();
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
    }

    // Agregar nodo sin posicion
    public void agregarNodo(int nodo) {
        if (!adyacencia.containsKey(nodo)) {
            adyacencia.put(nodo, new ArrayList<>());
        }
    }

    // Agregar nodo con posicion dentro del laberinto
    public void agregarNodo(int nodo, int fila, int columna) {
        agregarNodo(nodo);
        posiciones.put(nodo, new Posicion(fila, columna));
    }

    // Agregar conexion entre dos nodos
    public void agregarArista(int origen, int destino) {
        agregarNodo(origen);
        agregarNodo(destino);
        if (!adyacencia.get(origen).contains(destino)) {
            adyacencia.get(origen).add(destino);
        }
        if (!adyacencia.get(destino).contains(origen)) {
            adyacencia.get(destino).add(origen);
        }
    }

    // Establecer entrada y salida
    public void establecerInicioDestino(int inicio, int destino) {
        agregarNodo(inicio);
        agregarNodo(destino);
        this.inicio = inicio;
        this.destino = destino;
    }

    // Mostrar conexiones del grafo
    public void mostrarGrafo() {
        for (int nodo : adyacencia.keySet()) {
            System.out.println(nodo + " -> " + adyacencia.get(nodo));
        }
    }

    // Obtener vecinos en orden: arriba, derecha, abajo, izquierda
    private List<Integer> obtenerVecinosOrdenados(int nodoActual) {
        List<Integer> vecinos = new ArrayList<>(adyacencia.get(nodoActual));
        Posicion posicionActual = posiciones.get(nodoActual);
        // Si no hay coordenadas, ordenar por numero de nodo
        if (posicionActual == null) {
            Collections.sort(vecinos);
            return vecinos;
        }
        vecinos.sort((a, b) -> {
            Posicion posicionA = posiciones.get(a);
            Posicion posicionB = posiciones.get(b);
            if (posicionA == null || posicionB == null) {
                return Integer.compare(a, b);
            }
            int ordenA = obtenerDireccion(posicionActual, posicionA);
            int ordenB = obtenerDireccion(posicionActual, posicionB);
            if (ordenA != ordenB) {
                return Integer.compare(ordenA, ordenB);
            }
            return Integer.compare(a, b);
        });
        return vecinos;
    }

    // Determinar la direccion de un vecino
    private int obtenerDireccion(Posicion actual, Posicion vecino) {
        int diferenciaFila = vecino.fila - actual.fila;
        int diferenciaColumna = vecino.columna - actual.columna;
        if (diferenciaFila == -1 && diferenciaColumna == 0) {
            return 1; // Arriba
        }
        if (diferenciaFila == 0 && diferenciaColumna == 1) {
            return 2; // Derecha
        }
        if (diferenciaFila == 1 && diferenciaColumna == 0) {
            return 3; // Abajo
        }
        if (diferenciaFila == 0 && diferenciaColumna == -1) {
            return 4; // Izquierda
        }
        return 5; // Otra direccion
    }

    // DFS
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
        return new ArrayList<>(caminoDFS);
    }

    // Busqueda recursiva DFS
    private boolean buscarDFS(int nodoActual, Set<Integer> visitados) {
        visitados.add(nodoActual);
        ordenVisitaDFS.add(nodoActual);
        if (nodoActual == destino) {
            return true;
        }
        for (int vecino : obtenerVecinosOrdenados(nodoActual)) {
            if (!visitados.contains(vecino)) {
                predecesoresDFS.put(vecino, nodoActual);
                if (buscarDFS(vecino, visitados)) {
                    return true;
                }
            }
        }
        return false;
    }

    // BFS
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
            int nodoActual = cola.poll();
            ordenVisitaBFS.add(nodoActual);
            if (nodoActual == destino) {
                solucionBFS = true;
                break;
            }
            for (int vecino : obtenerVecinosOrdenados(nodoActual)) {
                if (!visitados.contains(vecino)) {
                    visitados.add(vecino);
                    predecesoresBFS.put(vecino, nodoActual);
                    cola.add(vecino);
                }
            }
        }
        if (solucionBFS) {
            caminoBFS = reconstruirCamino(predecesoresBFS);
        }
        return new ArrayList<>(caminoBFS);
    }

    // DIJKSTRA
    public List<Integer> caminoMasCorto() {
        ordenVisitaDijkstra.clear();
        caminoDijkstra.clear();
        distancias.clear();
        predecesoresDijkstra.clear();
        solucionDijkstra = false;
        // Inicializar todas las distancias como infinito
        for (int nodo : adyacencia.keySet()) {
            distancias.put(nodo, Integer.MAX_VALUE);
        }
        // La distancia al inicio es cero
        distancias.put(inicio, 0);
        // Cola de prioridad: menor distancia y, en empate, menor nodo
        PriorityQueue<NodoConDistancia> cola = new PriorityQueue<>(
                (a, b) -> {
                    int comparacion = Integer.compare(
                            a.distancia, b.distancia);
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
            int nodoActual = elemento.nodo;
            // Ignorar entradas antiguas de la cola
            if (elemento.distancia != distancias.get(nodoActual)) {
                continue;
            }
            if (procesados.contains(nodoActual)) {
                continue;
            }
            procesados.add(nodoActual);
            ordenVisitaDijkstra.add(nodoActual);
            // Si llegamos al destino, terminamos
            if (nodoActual == destino) {
                solucionDijkstra = true;
                break;
            }
            // Revisar vecinos en orden determinista
            for (int vecino : obtenerVecinosOrdenados(nodoActual)) {
                if (procesados.contains(vecino)) {
                    continue;
                }
                // Cada movimiento cuesta 1
                int nuevaDistancia = distancias.get(nodoActual) + 1;
                // Si encontramos una distancia menor
                if (nuevaDistancia < distancias.get(vecino)) {
                    distancias.put(vecino, nuevaDistancia);
                    predecesoresDijkstra.put(vecino, nodoActual);
                    cola.add(new NodoConDistancia(
                            vecino, nuevaDistancia));
                }
                // Si la distancia es igual, desempatar
                else if (nuevaDistancia == distancias.get(vecino)) {
                    Integer anterior = predecesoresDijkstra.get(vecino);
                    if (anterior == null || nodoActual < anterior) {
                        predecesoresDijkstra.put(vecino, nodoActual);
                    }
                }
            }
        }
        if (solucionDijkstra) {
            caminoDijkstra = reconstruirCamino(predecesoresDijkstra);
        }
        return new ArrayList<>(caminoDijkstra);
    }

    // RECONSTRUIR CAMINO
    private List<Integer> reconstruirCamino(
            Map<Integer, Integer> mapaPredecesores) {
        List<Integer> caminoEncontrado = new ArrayList<>();
        int nodoActual = destino;
        caminoEncontrado.add(nodoActual);
        while (nodoActual != inicio) {
            Integer anterior = mapaPredecesores.get(nodoActual);
            if (anterior == null) {
                return new ArrayList<>();
            }
            nodoActual = anterior;
            caminoEncontrado.add(nodoActual);
        }
        Collections.reverse(caminoEncontrado);
        return caminoEncontrado;
    }

    // GETTERS DFS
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

    // GETTERS BFS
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

    // GETTERS DIJKSTRA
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

    // CLASE AUXILIAR: POSICION
    private static class Posicion {
        private int fila;
        private int columna;

        public Posicion(int fila, int columna) {
            this.fila = fila;
            this.columna = columna;
        }
    }

    // CLASE AUXILIAR: DIJKSTRA
    private static class NodoConDistancia {
        private int nodo;
        private int distancia;

        public NodoConDistancia(int nodo, int distancia) {
            this.nodo = nodo;
            this.distancia = distancia;
        }
    }
}
