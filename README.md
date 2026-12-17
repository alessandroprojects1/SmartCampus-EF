# Smart Campus — Sistema de atención y priorización de solicitudes académicas

> **Curso:** Algoritmo y Estructura de Datos Basados en Inteligencia Artificial
> **Código:** 30710
> **Evaluación:** Evaluación Integral Final (EI)

## Integrantes

| Integrante | Rol | Aporte principal |
|---|---|---|
| Martha Sofia Lozano Paredes | Analista del problema y estructuras estáticas | Planteamiento del problema y modelado inicial (Actividad 1), vector de áreas de atención y matriz de carga de solicitudes por área y día (Actividad 2). |
| Yanhira Lizeth Gutiérrez Pérez | Desarrolladora del sistema base y estructuras dinámicas | Diseño del sistema Smart Campus (registro de estudiantes y solicitudes), lista enlazada simple de solicitudes (Actividad 3), y pila de historial y cola de atención por prioridad (Actividad 4). |
| José Fernando Frias Díaz | Desarrollador de recursividad y ordenamiento | Búsqueda recursiva de estudiantes y ordenamiento recursivo Merge Sort por nombre (Actividad 5). |
| Alessandro Ismael Gallo Quiroz | Desarrollador de grafos e integración | Grafo de áreas del campus con DFS, BFS y A* para calcular rutas (Actividad 6), integración de los módulos y gestión del repositorio en GitHub (Actividad 8). |
| Gianfranco Arturo Bernal Saravia | Desarrollador del árbol de decisión | Árbol de decisión que clasifica cada solicitud por área y prioridad, y su relación con la IA básica (Actividad 7). |

## Video de la exposición
🎥 [Ver video en YouTube](https://youtu.be/ah980RDROHI)

## Descripción del problema

### Actividad 1. Planteamiento del problema y modelado inicial

**Problema:** en la unidad de servicios académicos del campus, los estudiantes
presentan solicitudes (certificados, pagos, problemas con el aula virtual, becas,
etc.) que se reciben sin un orden claro: las urgentes esperan igual que las demás,
no se sabe a qué área derivar cada caso, no queda registro de lo atendido y el
estudiante no sabe cómo llegar al área que lo atenderá.

**Solución propuesta:** *Smart Campus*, un sistema por consola en Java que registra
estudiantes y solicitudes, clasifica cada solicitud con un árbol de decisión, la
atiende por prioridad y orden de llegada, guarda el historial, analiza la carga
por área y día, y calcula la ruta hacia el área de atención.

| Elemento | Descripción |
|---|---|
| **Datos de entrada** | Datos del estudiante (nombre, código, carrera), datos de la solicitud (código, descripción) y respuestas sí/no para clasificarla. |
| **Restricciones** | Códigos únicos; no se elimina un estudiante con solicitudes; las urgentes se atienden primero y, a igual prioridad, por orden de llegada; los pasillos del campus se recorren en ambos sentidos. |
| **Procesos principales** | Registrar, clasificar, encolar, atender, guardar historial, buscar, eliminar, ordenar, analizar carga y calcular rutas. |
| **Salida esperada** | Área y prioridad de cada solicitud, orden de atención, historial, reporte de carga (área y día más cargados) y ruta sugerida en metros. |

**Flujo del sistema:**

```text
Estudiante registra solicitud
        │
        ▼
Árbol de decisión → área + prioridad
        │
        ├──► Matriz de carga [área][día]   (se suma la solicitud)
        ├──► Lista enlazada                 (registro general)
        └──► Cola por prioridad             (espera su turno)
                    │
                    ▼  atender
              Pila (historial)  +  Grafo A* → ruta al área
```

**Uso de arreglos y matrices:** las áreas de atención son un conjunto **fijo**
(6 áreas), por eso se guardan en un **vector** con acceso directo por índice O(1);
ese mismo índice identifica cada área en la matriz, en el grafo y en el árbol.
La carga de solicitudes tiene dos dimensiones naturales, **área × día**, por eso se
usa una **matriz** que permite sumar por filas (carga por área) y por columnas
(carga por día).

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

**Archivo:** `CargaAreas.java`

### a. Vector de áreas de atención

Las áreas del campus son un conjunto fijo, por lo que se almacenan en un vector.
El índice de cada área es el mismo que se usa en la matriz, el grafo y el árbol de
decisión, así todo el sistema se refiere a la misma área con el mismo número.

```java
public static final String[] AREAS = {
    "Mesa de Partes",          // 0: entrada (origen de las rutas)
    "Secretaria Academica",    // 1
    "Caja",                    // 2
    "Laboratorio de Computo",  // 3
    "Bienestar Estudiantil",   // 4
    "Coordinacion Academica"   // 5
};
```

Operación de **búsqueda lineal** sobre el vector:

```java
public static int buscarArea(String nombre) {
    for (int i = 0; i < AREAS.length; i++) {
        if (AREAS[i].equalsIgnoreCase(nombre)) {
            return i;
        }
    }
    return -1;
}
```

### b. Matriz de carga `carga[área][día]`

Cada fila es un área y cada columna un día (Lun–Vie). Al registrar una solicitud,
se suma 1 en la celda del área decidida por el árbol y del día actual:

```java
public void registrar(int area, int dia) {
    carga[area][dia]++;          // acceso directo O(1)
}
```

**Consolidación por filas** (total por área) y **por columnas** (total por día):

```java
public int[] totalPorArea() {
    int[] totales = new int[AREAS.length];
    for (int i = 0; i < carga.length; i++) {
        for (int j = 0; j < carga[i].length; j++) {
            totales[i] += carga[i][j];
        }
    }
    return totales;
}
```

**Salida en consola (opción 18):**

```text
--- CARGA DE SOLICITUDES POR AREA Y DIA (MATRIZ) ---
Area                      Lun  Mar  Mie  Jue  Vie  Total
Secretaria Academica        9    6    5    7    9     36
Caja                        6    7    4    6    8     31
Laboratorio de Computo      3    4    6    2    3     18
Bienestar Estudiantil       3    3    2    4    1     13
Coordinacion Academica      1    2    3    2    2     10
Total por dia              22   22   20   21   23
Area con mas carga: Secretaria Academica
Dia con mas carga: Vie
```

### c. Eficiencia

| Operación | Complejidad |
|---|---|
| Acceso a un área o a una celda | O(1) |
| Búsqueda lineal de un área | O(n) |
| Total por área / por día | O(áreas × días) |
| Área o día con mayor carga | O(n) |

El vector y la matriz son adecuados porque el número de áreas y de días es fijo y
se necesita acceso directo por índice; no se requiere insertar ni eliminar áreas.

### Actividad 3. Estructuras lineales dinámicas (lista enlazada)

**Archivos:** `NodoSolicitud.java`, `ListaSolicitudes.java`

### a. ¿Por qué una lista enlazada simple?

La cantidad de solicitudes no se conoce de antemano y cambia todo el tiempo: se
registran nuevas y se eliminan las anuladas. La lista enlazada crece y se reduce
dinámicamente sin reservar espacio fijo y elimina un nodo solo reajustando enlaces.
Se eligió **lista simple** porque el registro solo se recorre hacia adelante; no se
necesita retroceder (lista doble) ni volver al inicio de forma cíclica (circular).

```text
inicio → [S1 | Ana] → [S2 | Mario] → [S3 | Ana] → null
```

### b. Operaciones implementadas

| Operación | Método | Complejidad |
|---|---|---|
| Inserción al final | `agregar()` | O(n) |
| Recorrido | `mostrar()`, `contar()` | O(n) |
| Búsqueda por código | `buscar()` | O(n) |
| Eliminación con reajuste de enlaces | `eliminar()` | O(n) |

**Eliminación** (reajusta el enlace del nodo anterior):

```java
if (actual.getSiguiente().getDato().getCodigo().equalsIgnoreCase(codigo)) {
    actual.setSiguiente(actual.getSiguiente().getSiguiente());
    System.out.println("Solicitud eliminada.");
    return;
}
```

**Salida en consola (opciones 14, 15 y 13, resumida):**

```text
Codigo de solicitud: S3
Solicitud encontrada:
Codigo: S3 | Estudiante: Ana Lopez | Area: Laboratorio de Computo
Codigo de solicitud a eliminar: S1
Solicitud eliminada.
Total de solicitudes: 2
```

### Actividad 4. Estructuras LIFO y FIFO (pila y cola)

**Archivos:** `ComparadorSolicitud.java`, `Main.java`

### a. Cola (FIFO) para atender solicitudes

Las solicitudes pendientes se atienden **en orden de llegada**, por eso se usa una
cola. Se le añadió prioridad: primero las *Urgentes* y, dentro de la misma
prioridad, la que llegó primero.

```java
public int compare(Solicitud a, Solicitud b) {
    int pa = a.getPrioridad().equalsIgnoreCase("Urgente") ? 0 : 1;
    int pb = b.getPrioridad().equalsIgnoreCase("Urgente") ? 0 : 1;
    if (pa != pb) {
        return Integer.compare(pa, pb);              // urgentes primero
    }
    return Long.compare(a.getLlegada(), b.getLlegada()); // luego, orden de llegada
}
```

### b. Pila (LIFO) para el historial

Cada solicitud atendida se apila (`push`) en el historial. Así, lo **último
atendido aparece primero**, que es lo que se necesita al revisar o corregir la
atención más reciente.

```java
Solicitud atendida = solicitudes.poll();   // sale de la cola
atendida.setEstado("Atendida");
historial.push(atendida);                  // entra a la pila
```

### c. ¿Por qué cada una y no la otra?

| Escenario | Estructura | Motivo |
|---|---|---|
| Atender solicitudes | **Cola (FIFO)** | Es justo atender primero a quien llegó primero. Una pila atendería al último y dejaría esperando a los primeros. |
| Historial de atención | **Pila (LIFO)** | Interesa ver primero lo más reciente. Una cola mostraría primero lo más antiguo. |

**Salida en consola (opciones 4 y 5, resumida):** se registraron S1 (Normal), S2 (Urgente)
y S3 (Normal); se atiende primero S2 por ser urgente, luego S1 y S3 por llegada.

```text
--- SOLICITUDES PENDIENTES ---
Codigo: S2 | Prioridad: Urgente
Codigo: S1 | Prioridad: Normal
Codigo: S3 | Prioridad: Normal
--- ATENDER SOLICITUD ---
Codigo: S2 | Estado: Atendida
```

### Actividad 5. Recursividad y ordenamiento recursivo

**Archivos:** `Main.java` (búsqueda recursiva), `Ordenamiento.java` (Merge Sort)

### a. Búsqueda recursiva de estudiantes

```java
public static int buscarRecursivo(ArrayList<Estudiante> estudiantes,
                                  String codigo, int indice) {
    if (indice >= estudiantes.size()) {
        return -1;                            // caso base 1: no existe
    }
    if (estudiantes.get(indice).getCodigo().equalsIgnoreCase(codigo)) {
        return indice;                        // caso base 2: encontrado
    }
    return buscarRecursivo(estudiantes, codigo, indice + 1); // llamada recursiva
}
```

- **Caso base 1:** el índice supera el tamaño de la lista → retorna `-1`.
- **Caso base 2:** el código coincide → retorna la posición.
- **Llamada recursiva:** busca en el siguiente índice; como el índice siempre
  aumenta, siempre se llega a un caso base.

### b. Merge Sort para ordenar estudiantes por nombre

```java
public static void mergeSort(ArrayList<Estudiante> lista, int left, int right) {
    if (left < right) {                       // caso base: un solo elemento
        int mid = (left + right) / 2;
        mergeSort(lista, left, mid);          // llamada recursiva: mitad izquierda
        mergeSort(lista, mid + 1, right);     // llamada recursiva: mitad derecha
        merge(lista, left, mid, right);       // combinar mitades ordenadas
    }
}
```

**Árbol de recursión** con `[Zoe, Ana, Mario]`:

```text
        [Zoe, Ana, Mario]
          /           \
    [Zoe, Ana]      [Mario]   ← caso base
      /     \
   [Zoe]   [Ana]              ← casos base
      \     /
    [Ana, Zoe]
          \           /
        [Ana, Mario, Zoe]
```

**Salida en consola (opción 9, resumida):**

```text
Estudiantes ordenados:
Nombre: Ana Lopez | Codigo: A1
Nombre: Mario Diaz | Codigo: A3
Nombre: Zoe Ramos | Codigo: A2
```

### c. ¿Por qué el enfoque recursivo?

- **O(n log n)** en el mejor, promedio y peor caso, frente a O(n²) de los
  ordenamientos simples.
- **Estable:** dos estudiantes con el mismo nombre conservan su orden original.
- **Divide y vencerás:** reduce el problema a listas de un elemento y solo combina.

### Actividad 6. Grafos y búsqueda

**Archivo:** `GrafoCampus.java`

### a. Representación del grafo

Las áreas del campus se modelaron como un grafo **no dirigido y ponderado**:
los nodos son las 6 áreas del vector `AREAS`, las aristas son los pasillos y el
peso es la distancia en metros. Se usa **lista de adyacencia** porque el grafo es
disperso (6 nodos, 7 aristas): ocupa O(V + E) frente a O(V²) de una matriz.

| Arista | Distancia |
|---|---|
| Mesa de Partes – Secretaría Académica | 50 m |
| Mesa de Partes – Caja | 70 m |
| Secretaría Académica – Laboratorio | 40 m |
| Caja – Laboratorio | 30 m |
| Caja – Bienestar | 60 m |
| Laboratorio – Coordinación | 80 m |
| Bienestar – Coordinación | 35 m |

### b. Algoritmos aplicados

| Algoritmo | Uso en el sistema | Lógica |
|---|---|---|
| **DFS** (recursivo) | Verificar que todas las áreas estén conectadas. | Avanza en profundidad y retrocede; si visita los 6 nodos, el campus está conectado. |
| **BFS** (cola) | Ruta con menos tramos. | Recorre por niveles; la primera vez que llega al destino usa el mínimo de tramos. |
| **A\*** | Ruta más corta en metros (se muestra al atender una solicitud). | Expande el nodo con menor `f = g + h`: `g` = metros recorridos, `h` = distancia en línea recta a la meta. |

```java
abiertos.add(new double[] {nuevoG + heuristica(a.destino, meta), a.destino});
```

### c. Resultado obtenido

**Salida en consola (opción 19, destino Coordinación Académica):**

```text
BFS (menos tramos): Mesa de Partes -> Secretaria Academica -> Laboratorio de Computo -> Coordinacion Academica [3 tramos, 170 m]
A* (menor distancia): Mesa de Partes -> Caja -> Bienestar Estudiantil -> Coordinacion Academica [3 tramos, 165 m]
```

**Salida en consola (opción 20):**

```text
Recorrido DFS: Mesa de Partes | Secretaria Academica | Laboratorio de Computo | Caja | Bienestar Estudiantil | Coordinacion Academica |
Todas las areas estan conectadas? Si
```

**Utilidad:** BFS no considera los metros (170 m). A\* usa la heurística para
llegar por la ruta más corta (165 m) explorando menos nodos; por eso el sistema
usa A\* para indicar al estudiante cómo llegar al área que atenderá su solicitud.

### Integración del sistema (Actividad 8)

Todas las estructuras trabajan sobre los mismos datos: el árbol decide el área,
la matriz registra la carga, la lista guarda el registro, la cola ordena la
atención, la pila guarda el historial y el grafo calcula la ruta al área.
`DatosCampus` y `ArchivoDatos` guardan todo en `smartcampus.dat` para no perder la
información al cerrar el programa.

### Actividad 7. Árbol de decisión (IA básica)

**Archivos:** `NodoDecision.java`, `ArbolDecision.java`

### a. ¿Qué decide el árbol?

Al registrar una solicitud, el sistema hace preguntas de sí/no y recorre el árbol
desde la raíz hasta una **hoja**, que contiene la decisión: **a qué área se deriva
y con qué prioridad**. Esa decisión alimenta la matriz de carga, la cola de
atención y la ruta del grafo.

```text
¿Es sobre pagos, deudas o boletas?
    SI: ¿Tiene una deuda que bloquea su matrícula?
        SI: => Caja [Urgente]
        NO: => Caja [Normal]
    NO: ¿Es sobre matrícula, notas o certificados?
        SI: ¿El trámite vence en las próximas 48 horas?
            SI: => Secretaría Académica [Urgente]
            NO: => Secretaría Académica [Normal]
        NO: ¿Es un problema con equipos, aula virtual o accesos?
            SI: ¿Le impide rendir una evaluación?
                SI: => Laboratorio de Cómputo [Urgente]
                NO: => Laboratorio de Cómputo [Normal]
            NO: ¿Es sobre salud, becas o apoyo personal?
                SI: ¿Es una situación de salud?
                    SI: => Bienestar Estudiantil [Urgente]
                    NO: => Bienestar Estudiantil [Normal]
                NO: => Coordinación Académica [Normal]
```

### b. Implementación

Cada nodo interno guarda una pregunta y dos ramas (`si`, `no`); cada hoja guarda
el área y la prioridad. La clasificación recorre el árbol hasta una hoja:

```java
public NodoDecision clasificar(Scanner entrada) {
    NodoDecision actual = raiz;
    while (!actual.esHoja()) {
        System.out.print(actual.pregunta + " (s/n): ");
        String r = entrada.nextLine().trim().toLowerCase();
        actual = r.equals("s") ? actual.si : actual.no;
    }
    return actual;
}
```

**Salida en consola (opción 2):**

```text
Es sobre pagos, deudas o boletas? (s/n): s
Tiene una deuda que bloquea su matricula? (s/n): s
Derivada a: Caja | Prioridad: Urgente
```

### c. Relación con la IA básica

El árbol de decisión es una técnica de **IA basada en reglas** (sistema experto):
representa el conocimiento del personal de atención como preguntas encadenadas y
toma la decisión automáticamente, igual que lo haría una persona con experiencia.
Reemplaza la elección manual de prioridad, reduce errores de derivación y hace que
la decisión sea **explicable**, porque se puede ver qué respuestas llevaron a ella.
Recorrerlo cuesta O(altura) = máximo 5 preguntas.

## Instrucciones de ejecución
1. Abrir la carpeta `EI_SmartCampus` en IntelliJ IDEA o NetBeans (proyecto Maven, Java 17).
2. Ejecutar `smartcampus.Main`.
3. Usar el menú por consola. La opción 17 guarda los datos en `smartcampus.dat` y la opción 0 sale del sistema.

## Capturas y evidencias

Las capturas de la ejecución de cada módulo se muestran en el video de la exposición.
