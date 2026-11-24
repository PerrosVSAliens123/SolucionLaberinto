
package solucionlaberinto1;

import java.util.Scanner;

public class PruebaLector {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese la ruta del laberinto: ");
        String ruta = scanner.nextLine();

        Laberinto laberinto = LectorLaberinto.cargar(ruta);

        if (laberinto != null) {

            System.out.println("\nLaberinto cargado correctamente.");

            System.out.println("Filas: " + laberinto.getFilas());
            System.out.println("Columnas: " + laberinto.getColumnas());

            System.out.println("Entrada: "
                    + laberinto.getFilaEntrada() + ", "
                    + laberinto.getColumnaEntrada());

            System.out.println("Salida: "
                    + laberinto.getFilaSalida() + ", "
                    + laberinto.getColumnaSalida());

            System.out.println("\nLaberinto:");

            for (int i = 0; i < laberinto.getFilas(); i++) {

                for (int j = 0; j < laberinto.getColumnas(); j++) {
                    System.out.print(laberinto.getMatriz()[i][j]);
                }

                System.out.println();
            }

        } else {
            System.out.println("No se pudo cargar el laberinto.");
        }

        scanner.close();
    }
}
