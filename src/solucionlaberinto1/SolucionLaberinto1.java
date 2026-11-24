
package solucionlaberinto1;

import java.util.Scanner;
import java.util.List;

public class SolucionLaberinto1 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int opcion = 0;

        Grafo grafoActual = null;

        boolean dfsEjecutado = false;
        boolean bfsEjecutado = false;
        boolean dijkstraEjecutado = false;

        do {
            System.out.println("\n<<<<<< MENU DE RESOLUCION DE LABERINTOS >>>>>>");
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
                        Grafo nuevoGrafo = cargarLaberinto(scanner);

                        if (nuevoGrafo != null) {

                            grafoActual = nuevoGrafo;

                            // Descartar resultados anteriores
                            dfsEjecutado = false;
                            bfsEjecutado = false;
                            dijkstraEjecutado = false;

                            System.out.println("Laberinto cargado correctamente.");

                        } else {
                            System.out.println("Error: No se pudo cargar el laberinto.");
                            System.out.println("Se conserva el laberinto anterior y sus resultados.");
                        }

                        break;

                    case 2:
                        if (grafoActual == null) {
                            System.out.println("\nError: Primero debe cargar un laberinto.");
                        } else {

                            System.out.println("\n[Opcion 2] Resolviendo con DFS...");

                            List<Integer> camino = grafoActual.DFS();

                            dfsEjecutado = true;

                            if (grafoActual.existeSolucionDFS()) {
                                System.out.println("Solucion DFS encontrada: " + camino);
                            } else {
                                System.out.println("DFS no encontro un camino hacia la salida.");
                            }
                        }

                        break;

                    case 3:
                        if (grafoActual == null) {
                            System.out.println("\nError: Primero debe cargar un laberinto.");
                        } else {

                            System.out.println("\n[Opcion 3] Resolviendo con BFS...");

                            List<Integer> camino = grafoActual.BFS();

                            bfsEjecutado = true;

                            if (grafoActual.existeSolucionBFS()) {
                                System.out.println("Solucion BFS encontrada: " + camino);
                            } else {
                                System.out.println("BFS no encontro un camino hacia la salida.");
                            }
                        }

                        break;

                    case 4:
                        if (grafoActual == null) {
                            System.out.println("\nError: Primero debe cargar un laberinto.");
                        } else {

                            System.out.println("\n[Opcion 4] Resolviendo con Dijkstra...");

                            List<Integer> camino = grafoActual.caminoMasCorto();

                            dijkstraEjecutado = true;

                            if (grafoActual.existeSolucionDijkstra()) {
                                System.out.println("Camino mas corto encontrado: " + camino);
                            } else {
                                System.out.println("Dijkstra no encontro un camino hacia la salida.");
                            }
                        }

                        break;

                    case 5:
                        if (grafoActual == null) {
                            System.out.println("\nError: Primero debe cargar un laberinto.");
                        } else {

                            System.out.println("\n[Opcion 5] MOSTRANDO LAS TRES SOLUCIONES");

                            // DFS
                            System.out.println("\n--- DFS ---");

                            if (dfsEjecutado) {
                                System.out.println("Orden de visita: "
                                        + grafoActual.getOrdenVisitaDFS());
                                System.out.println("Camino: "
                                        + grafoActual.getCaminoDFS());
                                System.out.println("Existe solucion: "
                                        + grafoActual.existeSolucionDFS());
                            } else {
                                System.out.println("DFS todavia no se ha ejecutado.");
                            }

                            // BFS
                            System.out.println("\n--- BFS ---");

                            if (bfsEjecutado) {
                                System.out.println("Orden de visita: "
                                        + grafoActual.getOrdenVisitaBFS());
                                System.out.println("Camino: "
                                        + grafoActual.getCaminoBFS());
                                System.out.println("Existe solucion: "
                                        + grafoActual.existeSolucionBFS());
                            } else {
                                System.out.println("BFS todavia no se ha ejecutado.");
                            }

                            // Dijkstra
                            System.out.println("\n--- DIJKSTRA ---");

                            if (dijkstraEjecutado) {
                                System.out.println("Orden de visita: "
                                        + grafoActual.getOrdenVisitaDijkstra());
                                System.out.println("Camino: "
                                        + grafoActual.getCaminoDijkstra());
                                System.out.println("Existe solucion: "
                                        + grafoActual.existeSolucionDijkstra());
                            } else {
                                System.out.println("Dijkstra todavia no se ha ejecutado.");
                            }
                        }

                        break;

                    case 6:
                        System.out.println("\nSaliendo del programa. ¡Hasta luego!");
                        break;

                    default:
                        System.out.println("\nError: Opcion no valida. Ingrese un numero del 1 al 6.");
                        break;
                }

            } else {
                System.out.println("\nError: Debe ingresar un valor numerico valido.");
                scanner.nextLine();
            }

        } while (opcion != 6);

        scanner.close();
    }
    private static Grafo cargarLaberinto(Scanner scanner) {

        System.out.print("Ingrese la ruta del laberinto: ");

        String ruta = scanner.nextLine();

        Laberinto laberinto = LectorLaberinto.cargar(ruta);

        if (laberinto == null) {
        return null;
        }

        Grafo grafo = new Grafo();

        grafo.construirDesdeLaberinto(laberinto);

        return grafo;
    }
}
