# Smart Campus — Sistema de atención y priorización de solicitudes académicas

> **Curso:** Algoritmo y Estructura de Datos Basados en Inteligencia Artificial
> **Código:** 30710
> **Evaluación:** Evaluación Integral Final (EI)

## Integrantes:

| Integrante | Rol | Aporte principal |
|---|---|---|
| Martha Sofia Lozano Paredes | Analista del problema y estructuras estáticas | Planteamiento del problema y modelado inicial (Actividad 1), vector de áreas de atención y matriz de carga de solicitudes por área y día (Actividad 2). |
| Yanhira Lizeth Gutiérrez Pérez | Desarrolladora del sistema base y estructuras dinámicas | Diseño del sistema Smart Campus (registro de estudiantes y solicitudes), lista enlazada simple de solicitudes (Actividad 3), y pila de historial y cola de atención por prioridad (Actividad 4). |
| José Fernando Frias Díaz | Desarrollador de recursividad y ordenamiento | Búsqueda recursiva de estudiantes y ordenamiento recursivo Merge Sort por nombre (Actividad 5). |
| Alessandro Ismael Gallo Quiroz | Desarrollador de grafos e integración | Grafo de áreas del campus con DFS, BFS y A* para calcular rutas (Actividad 6), integración de los módulos y gestión del repositorio en GitHub (Actividad 8). |
| Gianfranco Arturo Bernal Saravia | Desarrollador del árbol de decisión | Árbol de decisión que clasifica cada solicitud por área y prioridad, y su relación con la IA básica (Actividad 7). |

## Video de la exposición
🎥 [Ver video en YouTube](PEGAR_LINK_AQUI)

## Descripción del problema
<!-- Actividad 1: contexto, datos de entrada, restricciones, procesos y salida esperada -->

## Estructura del repositorio
```
EI_SmartCampus/
└── src/main/java/smartcampus/
    ├── Main.java                 # Menú principal e integración
    ├── Estudiante.java           # Datos del estudiante
    ├── Solicitud.java            # Datos de la solicitud (área, prioridad, llegada)
    ├── CargaAreas.java           # Act. 2: vector de áreas y matriz de carga
    ├── NodoSolicitud.java        # Act. 3: nodo de la lista enlazada
    ├── ListaSolicitudes.java     # Act. 3: lista enlazada simple
    ├── ComparadorSolicitud.java  # Act. 4: prioridad + orden de llegada de la cola
    ├── Ordenamiento.java         # Act. 5: Merge Sort recursivo
    ├── GrafoCampus.java          # Act. 6: grafo con DFS, BFS y A*
    ├── NodoDecision.java         # Act. 7: nodo del árbol
    ├── ArbolDecision.java        # Act. 7: árbol de decisión
    ├── DatosCampus.java          # Agrupa los datos para guardarlos
    └── ArchivoDatos.java         # Guarda y carga en archivo
```

## Estructuras utilizadas

### Actividad 2. Estructuras lineales estáticas (vector y matriz)
<!-- Responsable: ... -->

### Actividad 3. Estructuras lineales dinámicas (lista enlazada)
<!-- Responsable: ... -->

### Actividad 4. Estructuras LIFO y FIFO (pila y cola)
<!-- Responsable: ... -->

### Actividad 5. Recursividad y ordenamiento recursivo
<!-- Responsable: ... -->

### Actividad 6. Grafos y búsqueda
**Archivo:** `GrafoCampus.java` ### a. Representación del grafo Las áreas del campus se modelaron como un grafo **no dirigido y ponderado**: los nodos son las 6 áreas del vector `AREAS`, las aristas son los pasillos y el peso es la distancia en metros. Se usa **lista de adyacencia** porque el grafo es disperso (6 nodos, 7 aristas): ocupa O(V + E) frente a O(V²) de una matriz. | Arista | Distancia | |---|---| | Mesa de Partes – Secretaría Académica | 50 m | | Mesa de Partes – Caja | 70 m | | Secretaría Académica – Laboratorio | 40 m | | Caja – Laboratorio | 30 m | | Caja – Bienestar | 60 m | | Laboratorio – Coordinación | 80 m | | Bienestar – Coordinación | 35 m | ### b. Algoritmos aplicados | Algoritmo | Uso en el sistema | Lógica | |---|---|---| | **DFS** (recursivo) | Verificar que todas las áreas estén conectadas. | Avanza en profundidad y retrocede; si visita los 6 nodos, el campus está conectado. | | **BFS** (cola) | Ruta con menos tramos. | Recorre por niveles; la primera vez que llega al destino usa el mínimo de tramos. | | **A\*** | Ruta más corta en metros (se muestra al atender una solicitud). | Expande el nodo con menor `f = g + h`: `g` = metros recorridos, `h` = distancia en línea recta a la meta. | ```java abiertos.add(new double[] {nuevoG + heuristica(a.destino, meta), a.destino}); ``` ### c. Resultado obtenido **Salida en consola (opción 19, destino Coordinación Académica):** **Salida en consola (opción 20):** ```text BFS (menos tramos): Mesa de Partes -> Secretaria Academica -> Laboratorio de Computo -> Coordinacion Academica  [3 tramos, 170 m] A* (menor distancia): Mesa de Partes -> Caja -> Bienestar Estudiantil -> Coordinacion Academica  [3 tramos, 165 m] ``` ```text Recorrido DFS: Mesa de Partes | Secretaria Academica | Laboratorio de Computo | Caja | Bienestar Estudiantil | Coordinacion Academica | Todas las areas estan conectadas? Si ``` **Utilidad:** BFS no considera los metros (170 m). A\* usa la heurística para llegar por la ruta más corta (165 m) explorando menos nodos; por eso el sistema usa A\* para indicar al estudiante cómo llegar al área que atenderá su solicitud. ### Integración del sistema (Actividad 8) Todas las estructuras trabajan sobre los mismos datos: el árbol decide el área,la matriz registra la carga, la lista guarda el registro, la cola ordena la atención, la pila guarda el historial y el grafo calcula la ruta al área. `DatosCampus` y `ArchivoDatos` guardan todo en `smartcampus.dat` para no perder la información al cerrar el programa.

### Actividad 7. Árbol de decisión (IA básica)
<!-- Responsable: ... -->

## Instrucciones de ejecución
1. Abrir la carpeta `EI_SmartCampus` en IntelliJ IDEA o NetBeans (proyecto Maven, Java 17).
2. Ejecutar `smartcampus.Main`.
3. Usar el menú por consola. La opción 17 guarda los datos en `smartcampus.dat` y la opción 0 sale del sistema.

## Capturas y evidencias
<!-- Capturas de la ejecución de cada módulo -->
