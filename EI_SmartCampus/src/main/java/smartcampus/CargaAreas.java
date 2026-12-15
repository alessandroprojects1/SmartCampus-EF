package smartcampus;

import java.io.Serializable;
import java.time.DayOfWeek;
import java.time.LocalDate;

// ACTIVIDAD 2: estructuras lineales estaticas (vector y matriz)
// Vector AREAS: areas de atencion del campus (tamano fijo, acceso por indice O(1)).
// Matriz carga[area][dia]: cantidad de solicitudes por area y por dia de la semana.
public class CargaAreas implements Serializable {

    private static final long serialVersionUID = 1L;

    // El indice de cada area es el mismo que usa el grafo del campus
    public static final String[] AREAS = {
        "Mesa de Partes",
        "Secretaria Academica",
        "Caja",
        "Laboratorio de Computo",
        "Bienestar Estudiantil",
        "Coordinacion Academica"
    };

    public static final String[] DIAS = {"Lun", "Mar", "Mie", "Jue", "Vie"};

    // Carga inicial: solicitudes de la semana anterior (filas = areas, columnas = dias)
    private int[][] carga = {
        {0, 0, 0, 0, 0},
        {8, 6, 5, 7, 9},
        {5, 7, 4, 6, 8},
        {3, 4, 6, 2, 3},
        {2, 3, 2, 4, 1},
        {1, 2, 3, 2, 2}
    };

    // Busqueda lineal en el vector de areas: O(n)
    public static int buscarArea(String nombre) {
        for (int i = 0; i < AREAS.length; i++) {
            if (AREAS[i].equalsIgnoreCase(nombre)) {
                return i;
            }
        }
        return -1;
    }

    // Dia actual como indice de columna (sabado y domingo se cuentan en viernes)
    public static int diaActual() {
        DayOfWeek dia = LocalDate.now().getDayOfWeek();
        int indice = dia.getValue() - 1;   // lunes = 0
        return Math.min(indice, 4);
    }

    // Acceso directo a la celda: O(1)
    public void registrar(int area, int dia) {
        carga[area][dia]++;
    }

    // Recorre cada fila y suma sus columnas: O(areas x dias)
    public int[] totalPorArea() {
        int[] totales = new int[AREAS.length];
        for (int i = 0; i < carga.length; i++) {
            for (int j = 0; j < carga[i].length; j++) {
                totales[i] += carga[i][j];
            }
        }
        return totales;
    }

    // Recorre cada columna y suma sus filas: O(areas x dias)
    public int[] totalPorDia() {
        int[] totales = new int[DIAS.length];
        for (int j = 0; j < DIAS.length; j++) {
            for (int i = 0; i < carga.length; i++) {
                totales[j] += carga[i][j];
            }
        }
        return totales;
    }

    // Devuelve la posicion del mayor valor de un vector: O(n)
    private static int posicionMayor(int[] vector) {
        int mayor = 0;
        for (int i = 1; i < vector.length; i++) {
            if (vector[i] > vector[mayor]) {
                mayor = i;
            }
        }
        return mayor;
    }

    public void mostrarReporte() {
        int[] porArea = totalPorArea();
        int[] porDia = totalPorDia();

        System.out.println("\n--- CARGA DE SOLICITUDES POR AREA Y DIA (MATRIZ) ---");
        System.out.printf("%-24s", "Area");
        for (String d : DIAS) {
            System.out.printf("%5s", d);
        }
        System.out.printf("%7s%n", "Total");

        for (int i = 1; i < AREAS.length; i++) {      // la fila 0 es la entrada, no recibe solicitudes
            System.out.printf("%-24s", AREAS[i]);
            for (int j = 0; j < DIAS.length; j++) {
                System.out.printf("%5d", carga[i][j]);
            }
            System.out.printf("%7d%n", porArea[i]);
        }

        System.out.printf("%-24s", "Total por dia");
        for (int t : porDia) {
            System.out.printf("%5d", t);
        }
        System.out.println();

        System.out.println("Area con mas carga: " + AREAS[posicionMayor(porArea)]);
        System.out.println("Dia con mas carga: " + DIAS[posicionMayor(porDia)]);
    }
}
