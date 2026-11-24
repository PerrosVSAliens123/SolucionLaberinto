package solucionlaberinto1;

import java.util.Hashtable;
import java.util.Collection;

public class Vertices {

    private Hashtable<Integer, Vertice> vertices;

    public Vertices() {
        vertices = new Hashtable<>();
    }

    public void agregar(Vertice vertice) {
        vertices.put(vertice.getId(), vertice);
    }

    public Vertice obtener(int id) {
        return vertices.get(id);
    }

    public boolean contiene(int id) {
        return vertices.containsKey(id);
    }

    public Collection<Vertice> obtenerTodos() {
        return vertices.values();
    }

    public int getCantidad() {
        return vertices.size();
    }
}