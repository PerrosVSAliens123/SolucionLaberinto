package solucionlaberinto1;

public class Arcos {

    private Vertice origen;
    private Vertice destino;
    private int costo;

    public Arcos(Vertice origen, Vertice destino) {
        this.origen = origen;
        this.destino = destino;
        this.costo = 1;
    }

    public Vertice getOrigen() {
        return origen;
    }

    public Vertice getDestino() {
        return destino;
    }

    public int getCosto() {
        return costo;
    }
}