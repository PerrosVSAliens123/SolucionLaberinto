package solucionlaberinto1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;
import java.nio.file.InvalidPathException;
import java.util.List;

public class LectorLaberinto {

    public static Laberinto cargar(String ruta) {

        try {

            Path archivo = Path.of(ruta);

            if (!Files.exists(archivo)) {
                throw new Exception("El archivo no existe.");
            }

            if (!Files.isRegularFile(archivo)) {
                throw new Exception("La ruta no corresponde a un archivo.");
            }

            if (!Files.isReadable(archivo)) {
                throw new Exception("No se puede leer el archivo.");
            }

            List<String> lineas = Files.readAllLines(
                    archivo, StandardCharsets.UTF_8);

            if (lineas.isEmpty()) {
                throw new Exception("El archivo esta vacio.");
            }

            int filas = lineas.size();
            int columnas = lineas.get(0).length();

            if (columnas == 0) {
                throw new Exception("El laberinto esta vacio.");
            }

            char[][] matriz = new char[filas][columnas];

            for (int fila = 0; fila < filas; fila++) {

                String linea = lineas.get(fila);

                if (linea.length() != columnas) {
                    throw new Exception(
                            "La fila " + (fila + 1)
                            + " tiene una longitud diferente.");
                }

                for (int columna = 0; columna < columnas; columna++) {

                    char caracter = linea.charAt(columna);

                    if (caracter != '+'
                            && caracter != '-'
                            && caracter != '|'
                            && caracter != ' '
                            && caracter != '#') {

                        throw new Exception(
                                "Caracter no valido '" + caracter
                                + "' en fila " + (fila + 1)
                                + ", columna " + (columna + 1) + ".");
                    }

                    matriz[fila][columna] = caracter;
                }
            }

            int posicionesPerimetro = 0;

            int filaEntrada = -1;
            int columnaEntrada = -1;

            int filaSalida = -1;
            int columnaSalida = -1;

            for (int fila = 0; fila < filas; fila++) {

                for (int columna = 0; columna < columnas; columna++) {

                    boolean esPerimetro =
                            fila == 0
                            || fila == filas - 1
                            || columna == 0
                            || columna == columnas - 1;

                    if (esPerimetro
                            && esTransitable(matriz[fila][columna])) {

                        posicionesPerimetro++;

                        if (posicionesPerimetro == 1) {
                            filaEntrada = fila;
                            columnaEntrada = columna;
                        }

                        if (posicionesPerimetro == 2) {
                            filaSalida = fila;
                            columnaSalida = columna;
                        }
                    }
                }
            }

            if (posicionesPerimetro != 2) {
                throw new Exception(
                        "El laberinto debe tener exactamente dos "
                        + "entradas transitables en el perimetro.");
            }

            return new Laberinto(
                    matriz,
                    filaEntrada,
                    columnaEntrada,
                    filaSalida,
                    columnaSalida
            );

        } catch (InvalidPathException e) {

            System.out.println("Error: Ruta no valida.");

        } catch (IOException e) {

            System.out.println("Error: No se pudo leer el archivo.");

        } catch (SecurityException e) {

            System.out.println("Error: No tienes permisos para acceder al archivo.");

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }

        return null;
    }

    private static boolean esTransitable(char caracter) {

        return caracter == ' ' || caracter == '#';
    }
}
