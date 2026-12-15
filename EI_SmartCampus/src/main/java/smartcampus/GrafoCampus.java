package smartcampus;

import java.util.LinkedList;
import java.util.PriorityQueue;

// ACTIVIDAD 6: grafos y busqueda
// Grafo no dirigido y ponderado de las areas del campus (lista de adyacencia).
// DFS: verifica que todas las areas esten conectadas.
// BFS: ruta con menos tramos.  A*: ruta mas corta en metros.
public class GrafoCampus {

    private static class Arista {
        int destino;
        int metros;

        Arista(int destino, int metros) {
            this.destino = destino;
            this.metros = metros;
        }
    }

    private int V;
    private LinkedList<Arista>[] adj;
    private String[] nombres;
    private int[][] coordenadas;   // posicion (x, y) en metros, usada por la heuristica de A*

    @SuppressWarnings("unchecked")
    public GrafoCampus() {
        nombres = CargaAreas.AREAS;
        V = nombres.length;
        adj = new LinkedList[V];
        for (int i = 0; i < V; i++) {
            adj[i] = new LinkedList<>();
        }

        coordenadas = new int[][] {
            {0, 0}, {21, 43}, {52, 30}, {35, 13}, {93, 10}, {106, -19}
        };

        addEdge(0, 1, 50);   // Mesa de Partes - Secretaria Academica
        addEdge(0, 2, 70);   // Mesa de Partes - Caja
        addEdge(1, 3, 40);   // Secretaria Academica - Laboratorio
        addEdge(2, 3, 30);   // Caja - Laboratorio
        addEdge(2, 4, 60);   // Caja - Bienestar
        addEdge(3, 5, 80);   // Laboratorio - Coordinacion
        addEdge(4, 5, 35);   // Bienestar - Coordinacion
    }

    // No dirigido: el pasillo se recorre en ambos sentidos
    public void addEdge(int v, int w, int metros) {
        adj[v].add(new Arista(w, metros));
        adj[w].add(new Arista(v, metros));
    }

    public void mostrar() {
        System.out.println("\n--- MAPA DE AREAS (LISTA DE ADYACENCIA) ---");
        for (int i = 0; i < V; i++) {
            System.out.print(i + " " + nombres[i] + " -> ");
            for (Arista a : adj[i]) {
                System.out.print(nombres[a.destino] + " (" + a.metros + " m)  ");
            }
            System.out.println();
        }
    }

    // ---------- DFS recursivo ----------
    private void DFS(int v, boolean[] visitado) {
        visitado[v] = true;
        System.out.print(nombres[v] + " | ");
        for (Arista a : adj[v]) {
            if (!visitado[a.destino]) {        // caso recursivo
                DFS(a.destino, visitado);
            }
        }                                      // caso base: sin vecinos por visitar
    }

    public boolean estaConectado() {
        boolean[] visitado = new boolean[V];
        System.out.print("Recorrido DFS: ");
        DFS(0, visitado);
        System.out.println();
        for (boolean v : visitado) {
            if (!v) {
                return false;
            }
        }
        return true;
    }

    // ---------- BFS: ruta con menos tramos ----------
    public void rutaMenosTramos(int origen, int destino) {
        boolean[] visitado = new boolean[V];
        int[] padre = new int[V];
        LinkedList<Integer> cola = new LinkedList<>();

        visitado[origen] = true;
        padre[origen] = -1;
        cola.add(origen);

        while (!cola.isEmpty()) {
            int nodo = cola.poll();
            if (nodo == destino) {
                break;
            }
            for (Arista a : adj[nodo]) {
                if (!visitado[a.destino]) {
                    visitado[a.destino] = true;
                    padre[a.destino] = nodo;
                    cola.add(a.destino);
                }
            }
        }
        imprimirRuta("BFS (menos tramos)", padre, destino);
    }

    // ---------- A*: ruta mas corta en metros ----------
    private double heuristica(int nodo, int meta) {
        double dx = coordenadas[nodo][0] - coordenadas[meta][0];
        double dy = coordenadas[nodo][1] - coordenadas[meta][1];
        return Math.sqrt(dx * dx + dy * dy);   // distancia en linea recta
    }

    public void rutaAEstrella(int origen, int meta) {
        double[] g = new double[V];
        int[] padre = new int[V];
        boolean[] cerrado = new boolean[V];
        for (int i = 0; i < V; i++) {
            g[i] = Double.MAX_VALUE;
            padre[i] = -1;
        }
        g[origen] = 0;

        // Cada elemento: {f, nodo}. Se expande siempre el de menor f = g + h
        PriorityQueue<double[]> abiertos =
                new PriorityQueue<>((a, b) -> Double.compare(a[0], b[0]));
        abiertos.add(new double[] {heuristica(origen, meta), origen});

        int expandidos = 0;
        while (!abiertos.isEmpty()) {
            int actual = (int) abiertos.poll()[1];
            if (cerrado[actual]) {
                continue;
            }
            cerrado[actual] = true;
            expandidos++;
            if (actual == meta) {
                break;
            }
            for (Arista a : adj[actual]) {
                double nuevoG = g[actual] + a.metros;
                if (!cerrado[a.destino] && nuevoG < g[a.destino]) {
                    g[a.destino] = nuevoG;
                    padre[a.destino] = actual;
                    abiertos.add(new double[] {nuevoG + heuristica(a.destino, meta), a.destino});
                }
            }
        }
        imprimirRuta("A* (menor distancia)", padre, meta);
        System.out.println("   Nodos expandidos por A*: " + expandidos);
    }

    private void imprimirRuta(String titulo, int[] padre, int destino) {
        LinkedList<Integer> ruta = new LinkedList<>();
        for (int actual = destino; actual != -1; actual = padre[actual]) {
            ruta.addFirst(actual);
        }
        int metros = 0;
        for (int i = 0; i < ruta.size() - 1; i++) {
            metros += distancia(ruta.get(i), ruta.get(i + 1));
        }
        System.out.print(titulo + ": ");
        for (int i = 0; i < ruta.size(); i++) {
            System.out.print(nombres[ruta.get(i)]);
            if (i < ruta.size() - 1) {
                System.out.print(" -> ");
            }
        }
        System.out.println("  [" + (ruta.size() - 1) + " tramos, " + metros + " m]");
    }

    private int distancia(int v, int w) {
        for (Arista a : adj[v]) {
            if (a.destino == w) {
                return a.metros;
            }
        }
        return 0;
    }
}
