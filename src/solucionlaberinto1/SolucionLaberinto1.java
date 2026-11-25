
package solucionlaberinto1;

import java.util.Scanner;
import java.util.List;
import java.util.HashSet;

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

                            grafoActual.despliegaLaberinto(
                                    grafoActual.getOrdenVisitaDFS()
                            );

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

                            grafoActual.despliegaLaberinto(
                                    grafoActual.getOrdenVisitaBFS()
                            );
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

                            grafoActual.despliegaLaberinto(
                                    grafoActual.getOrdenVisitaDijkstra()
                            );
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

                            // Ejecutar DFS si todavia no se ha realizado
                            if (!dfsEjecutado) {
                                System.out.println("\nCalculando DFS...");
                                grafoActual.DFS();
                                dfsEjecutado = true;
                            }

                            // Ejecutar BFS si todavia no se ha realizado
                            if (!bfsEjecutado) {
                                System.out.println("\nCalculando BFS...");
                                grafoActual.BFS();
                                bfsEjecutado = true;
                            }

                            // Ejecutar Dijkstra si todavia no se ha realizado
                            if (!dijkstraEjecutado) {
                                System.out.println("\nCalculando Dijkstra...");
                                grafoActual.caminoMasCorto();
                                dijkstraEjecutado = true;
                            }

                            // Mostrar resultados DFS
                            mostrarResumen(
                                    "DFS",
                                    grafoActual,
                                    grafoActual.getOrdenVisitaDFS(),
                                    grafoActual.getCaminoDFS(),
                                    grafoActual.existeSolucionDFS()
                            );

                            // Mostrar resultados BFS
                            mostrarResumen(
                                    "BFS",
                                    grafoActual,
                                    grafoActual.getOrdenVisitaBFS(),
                                    grafoActual.getCaminoBFS(),
                                    grafoActual.existeSolucionBFS()
                            );

                            // Mostrar resultados Dijkstra
                            mostrarResumen(
                                    "DIJKSTRA",
                                    grafoActual,
                                    grafoActual.getOrdenVisitaDijkstra(),
                                    grafoActual.getCaminoDijkstra(),
                                    grafoActual.existeSolucionDijkstra()
                            );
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
    // MOSTRAR RESUMEN DE CADA ALGORITMO
    private static void mostrarResumen(
            String nombre,
            Grafo grafo,
            List<Integer> ordenVisita,
            List<Integer> camino,
            boolean existeSolucion) {

        System.out.println("\n================================");
        System.out.println("       RESULTADO " + nombre);
        System.out.println("================================");

        int cantidadVisitados = new HashSet<>(
                ordenVisita
        ).size();

        System.out.println("Algoritmo: " + nombre);
        System.out.println("Vertices visitados: " + cantidadVisitados);

        if (existeSolucion) {

            int movimientos = Math.max(0, camino.size() - 1);

            System.out.println("Camino encontrado: " + camino);
            System.out.println("Longitud en movimientos: " + movimientos);

            System.out.println("\nLaberinto con camino final:");

            grafo.mostrarLaberintoConCamino(camino);

        } else {

            System.out.println("No se encontro una solucion.");
            System.out.println("Longitud en movimientos: No disponible.");
        }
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
