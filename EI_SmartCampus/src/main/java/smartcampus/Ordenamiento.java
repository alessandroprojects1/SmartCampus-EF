package smartcampus;

import java.util.ArrayList;

// ACTIVIDAD 5: ordenamiento recursivo (Merge Sort, divide y venceras)
// Ordena la lista de estudiantes por nombre en O(n log n).
public class Ordenamiento {

    public static void mergeSort(ArrayList<Estudiante> lista, int left, int right) {
        if (left < right) {                       // caso base: un solo elemento (left == right)
            int mid = (left + right) / 2;
            mergeSort(lista, left, mid);          // llamada recursiva: mitad izquierda
            mergeSort(lista, mid + 1, right);     // llamada recursiva: mitad derecha
            merge(lista, left, mid, right);       // combinar las dos mitades ordenadas
        }
    }

    private static void merge(ArrayList<Estudiante> lista, int left, int mid, int right) {
        ArrayList<Estudiante> L = new ArrayList<>(lista.subList(left, mid + 1));
        ArrayList<Estudiante> R = new ArrayList<>(lista.subList(mid + 1, right + 1));

        int i = 0, j = 0, k = left;

        while (i < L.size() && j < R.size()) {
            if (L.get(i).getNombre().compareToIgnoreCase(R.get(j).getNombre()) <= 0) {
                lista.set(k, L.get(i));
                i++;
            } else {
                lista.set(k, R.get(j));
                j++;
            }
            k++;
        }
        while (i < L.size()) { lista.set(k, L.get(i)); i++; k++; }
        while (j < R.size()) { lista.set(k, R.get(j)); j++; k++; }
    }
}
