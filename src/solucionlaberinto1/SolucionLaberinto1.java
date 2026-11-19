package solucionlaberinto1;

import java.util.Scanner;

public class SolucionLaberinto1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion = 0;
        
        boolean laberintoCargado = false;
        do {
            System.out.println("\n<<<<<<<MENU DE RESOLUCION DE LABERINTOS>>>>>>>>");
            System.out.println("1. Cargar laberinto");
            System.out.println("2. Resolver laberinto con DFS");
            System.out.println("3. Resolver laberinto con BFS");
            System.out.println("4. Resolver laberinto con Dijkstra (camino mas corto)");
            System.out.println("5. Mostrar las tres soluciones");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opcion: ");

            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine();

                switch (opcion) {
                    case 1:
                        System.out.println("\n[Opcion 1] Cargando laberinto...");

                        laberintoCargado = true; 
                        break;

                    case 2:
                        if (!laberintoCargado) {
                            System.out.println("\nError: Primero debe cargar un laberinto (Opcion 1).");
                        } else {
                            System.out.println("\n[Opcion 2] Resolviendo laberinto con DFS...");
                        }
                        break;

                    case 3:
                        if (!laberintoCargado) {
                            System.out.println("\nError: Primero debe cargar un laberinto (Opcion 1).");
                        } else {
                            System.out.println("\n[Opcion 3] Resolviendo laberinto con BFS...");
                        }
                        break;

                    case 4:
                        if (!laberintoCargado) {
                            System.out.println("\nError: Primero debe cargar un laberinto (Opcion 1).");
                        } else {
                            System.out.println("\n[Opcion 4] Resolviendo laberinto con Dijkstra...");
                        }
                        break;

                    case 5:
                        if (!laberintoCargado) {
                            System.out.println("\nError: Primero debe cargar un laberinto (Opcion 1).");
                        } else {
                            System.out.println("\n[Opcion 5] Mostrando las tres soluciones...");
                        }
                        break;

                    case 6:
                        System.out.println("\nSaliendo del programa. ¡Hasta luego!");
                        break;

                    default:
                        System.out.println("\nError: Opción no válida. Por favor, ingrese un número del 1 al 6.");
                        break;
                }
            } else {
                //pe
                System.out.println("\nError: Debe ingresar un valor numérico válido.");
                scanner.next();
            }
        } while (opcion != 6);
        scanner.close();
    }
}