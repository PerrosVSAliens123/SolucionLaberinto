# Solucionador de laberintos

Programa de consola desarrollado en Java que carga un laberinto desde un archivo `.txt`, lo representa como un grafo y busca una ruta desde la entrada hasta la salida usando DFS, BFS y Dijkstra.

## Equipo y responsabilidades

- **Aaron (Tyrondp):** menú principal y control de estado; visualización del laberinto y opción 5; README, medición de tiempos y extras.
- **Arca (Blackys01):** implementación de DFS y BFS; implementación de Dijkstra (`caminoMasCorto`).
- **Diego (PerrosVSAliens123
):** clases `Vertice`, `Arcos`, `Vertices` y `Grafo`; lectura y validación de archivos del laberinto; configuración del repositorio, `.gitignore` y ejemplos.

## Entrega

**28 de noviembre de 2026, 23:59.**

## Requisitos

- JDK 11 o superior.
- NetBeans o una terminal con `javac` y `java`.
- Un archivo de texto `.txt` con el laberinto.
- No se requieren dependencias externas; se utilizan clases incluidas en Java.

Se requiere Java 11 porque el lector de archivos utiliza `Path.of()`.

## Compilar y ejecutar

**En NetBeans:** abrir el proyecto, ejecutar *Clean and Build* y después ejecutar `solucionlaberinto1.SolucionLaberinto1`.

**Desde terminal**, si los fuentes están en `src/solucionlaberinto1/`:

```bash
javac -encoding UTF-8 -d build/classes src/solucionlaberinto1/*.java
java -cp build/classes solucionlaberinto1.SolucionLaberinto1
```

## Archivo de entrada

El archivo debe contener una matriz rectangular: todas las filas deben tener la misma longitud. Se aceptan estos caracteres:

| Carácter | Uso en el código actual |
|---|---|
| `+`, `-`, `|` | Pared |
| espacio | Celda transitable |
| `#` | Celda transitable; se usa también para abrir el perímetro |

El archivo debe tener exactamente dos celdas transitables en el perímetro. La primera que se encuentre al recorrer la matriz de arriba hacia abajo y de izquierda a derecha se toma como entrada; la segunda, como salida. No eliminar espacios al inicio o al final de las líneas.

Ejemplo de archivo válido (`laberinto.txt`):

```text
+---+---+
#       |
+---+   +
|       #
+---+---+
```

En el menú, seleccionar la opción 1 e introducir la ruta del archivo.

## Menú

1. Cargar laberinto.
2. Resolver con DFS.
3. Resolver con BFS.
4. Resolver con Dijkstra.
5. Mostrar las tres soluciones y sus resúmenes. Si algún algoritmo todavía no se ejecutó, la opción 5 lo ejecuta.
6. Salir.

Las opciones 2 a 5 requieren cargar primero un laberinto.

## Símbolos de visualización

- `+`, `-`, `|`: paredes originales.
- `S`: entrada.
- `E`: salida.
- `B`: entrada y salida en la misma celda.
- `.`: vértice visitado.
- `@`: último vértice visitado.
- `*`: vértice que pertenece al camino encontrado.
- Espacio: pasillo sin marcar.
- `#`: celda transitable según el formato actual.

La visualización marca las posiciones de los vértices y el camino calculado; no agrega movimientos ni conexiones que no existan en el grafo.

## Representación del grafo

Se utiliza una **lista de adyacencia**: `Grafo` mantiene los vértices con `Vertices` y registra los arcos de cada identificador mediante `Map<Integer, List<Arcos>>`.

Como alternativa se podría utilizar una matriz de adyacencia. Esta permite consultar una conexión directamente, pero ocupa espacio proporcional a `V × V`; la lista de adyacencia ocupa espacio proporcional a `V + E` y es adecuada para laberintos donde cada vértice tiene pocos vecinos.

## Dijkstra: orden y desempate

La cola de prioridad de Dijkstra ordena primero por distancia acumulada y, cuando hay empate, por el identificador menor del vértice. Los vecinos se revisan en el orden arriba, derecha, abajo e izquierda; si persiste el empate, se usa el identificador menor. Si se encuentra otra ruta de igual costo, se conserva el primer predecesor registrado.

## Medición de tiempos

El tiempo de ejecución de DFS, BFS y Dijkstra se mide con `System.nanoTime()`, tomando una marca inmediatamente antes y otra después de ejecutar el algoritmo. El resultado se muestra en nanosegundos y en milisegundos. La medición no incluye el tiempo de dibujar el laberinto ni la interacción con la consola.

Como extra, se puede comparar el menor tiempo registrado entre los tres algoritmos para el laberinto cargado. Los tiempos dependen del equipo, de la JVM y del tamaño del laberinto; una sola ejecución es una referencia y no una prueba de rendimiento definitiva.

## Uso de inteligencia artificial

Se utilizó IA como herramienta de apoyo para organizar la documentación, comprender y revisar partes del código , El equipo revisa e integra los cambios y es responsable de las pruebas y del resultado final.
