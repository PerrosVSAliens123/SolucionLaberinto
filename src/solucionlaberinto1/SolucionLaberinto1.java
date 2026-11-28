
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
        // Tiempos de ejecucion en nanosegundos
        long tiempoDFS = -1;
        long tiempoBFS = -1;
        long tiempoDijkstra = -1;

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
                            tiempoDFS = -1;
                            tiempoBFS = -1;
                            tiempoDijkstra = -1;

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

                            long inicioMedicionDFS = System.nanoTime();

                            List<Integer> camino = grafoActual.DFS();

                            tiempoDFS = System.nanoTime() - inicioMedicionDFS;

                            System.out.println("Tiempo DFS: " + tiempoDFS
                                    + " nanosegundos ("
                                    + (tiempoDFS / 1_000_000.0) + " ms)");                            dfsEjecutado = true;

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

                            long inicioMedicionBFS = System.nanoTime();

                            List<Integer> camino = grafoActual.BFS();

                            tiempoBFS = System.nanoTime() - inicioMedicionBFS;

                            System.out.println("Tiempo BFS: " + tiempoBFS
                                    + " nanosegundos ("
                                    + (tiempoBFS / 1_000_000.0) + " ms)");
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

                            long inicioMedicionDijkstra = System.nanoTime();

                            List<Integer> camino = grafoActual.caminoMasCorto();

                            tiempoDijkstra = System.nanoTime() - inicioMedicionDijkstra;

                            System.out.println("Tiempo Dijkstra: " + tiempoDijkstra
                                    + " nanosegundos ("
                                    + (tiempoDijkstra / 1_000_000.0) + " ms)");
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

                                long inicioMedicionDFS = System.nanoTime();

                                grafoActual.DFS();

                                tiempoDFS = System.nanoTime() - inicioMedicionDFS;

                                dfsEjecutado = true;
                            }

                            // Ejecutar BFS si todavia no se ha realizado
                            if (!bfsEjecutado) {

                                System.out.println("\nCalculando BFS...");

                                long inicioMedicionBFS = System.nanoTime();

                                grafoActual.BFS();

                                tiempoBFS = System.nanoTime() - inicioMedicionBFS;

                                bfsEjecutado = true;
                            }
                            // Ejecutar Dijkstra si todavia no se ha realizado
                            if (!dijkstraEjecutado) {

                                System.out.println("\nCalculando Dijkstra...");

                                long inicioMedicionDijkstra = System.nanoTime();

                                grafoActual.caminoMasCorto();

                                tiempoDijkstra = System.nanoTime() - inicioMedicionDijkstra;

                                dijkstraEjecutado = true;
                            }

                            // Mostrar resultados DFS
                            mostrarResumen(
                                    "DFS",
                                    grafoActual,
                                    grafoActual.getOrdenVisitaDFS(),
                                    grafoActual.getCaminoDFS(),
                                    grafoActual.existeSolucionDFS(),
                                    tiempoDFS
                            );

// Mostrar resultados BFS
                            mostrarResumen(
                                    "BFS",
                                    grafoActual,
                                    grafoActual.getOrdenVisitaBFS(),
                                    grafoActual.getCaminoBFS(),
                                    grafoActual.existeSolucionBFS(),
                                    tiempoBFS
                            );

// Mostrar resultados Dijkstra
                            mostrarResumen(
                                    "DIJKSTRA",
                                    grafoActual,
                                    grafoActual.getOrdenVisitaDijkstra(),
                                    grafoActual.getCaminoDijkstra(),
                                    grafoActual.existeSolucionDijkstra(),
                                    tiempoDijkstra
                            );
                            mostrarComparacionTiempos(
                                    tiempoDFS,
                                    tiempoBFS,
                                    tiempoDijkstra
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
    // COMPARAR TIEMPOS DE LOS ALGORITMOS
    private static void mostrarComparacionTiempos(
            long tiempoDFS,
            long tiempoBFS,
            long tiempoDijkstra) {

        System.out.println("\n================================");
        System.out.println("     COMPARACION DE TIEMPOS");
        System.out.println("================================");

        String algoritmoMasRapido = "DFS";
        long menorTiempo = tiempoDFS;

        if (tiempoBFS < menorTiempo) {
            menorTiempo = tiempoBFS;
            algoritmoMasRapido = "BFS";
        }

        if (tiempoDijkstra < menorTiempo) {
            menorTiempo = tiempoDijkstra;
            algoritmoMasRapido = "DIJKSTRA";
        }

        System.out.println("Menor tiempo observado: "
                + algoritmoMasRapido);

        System.out.println("Tiempo: " + menorTiempo
                + " nanosegundos ("
                + (menorTiempo / 1_000_000.0) + " ms)");
    }
    // MOSTRAR RESUMEN DE CADA ALGORITMO
    private static void mostrarResumen(
            String nombre,
            Grafo grafo,
            List<Integer> ordenVisita,
            List<Integer> camino,
            boolean existeSolucion,
            long tiempoNanosegundos) {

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
