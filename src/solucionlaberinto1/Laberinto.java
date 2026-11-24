package solucionlaberinto1;

public class Laberinto {

    private char[][] matriz;
    private int filas;
    private int columnas;

    private int filaEntrada;
    private int columnaEntrada;

    private int filaSalida;
    private int columnaSalida;

    public Laberinto(char[][] matriz, int filaEntrada,
            int columnaEntrada, int filaSalida, int columnaSalida) {

        this.matriz = matriz;
        this.filas = matriz.length;
        this.columnas = matriz[0].length;

        this.filaEntrada = filaEntrada;
        this.columnaEntrada = columnaEntrada;

        this.filaSalida = filaSalida;
        this.columnaSalida = columnaSalida;
    }

    public char[][] getMatriz() {
        return matriz;
    }

    public int getFilas() {
        return filas;
    }

    public int getColumnas() {
        return columnas;
    }

    public int getFilaEntrada() {
        return filaEntrada;
    }

    public int getColumnaEntrada() {
        return columnaEntrada;
    }

    public int getFilaSalida() {
        return filaSalida;
    }

    public int getColumnaSalida() {
        return columnaSalida;
    }
}
