package smartcampus;

import java.util.Scanner;

// ACTIVIDAD 7: arbol de decision (IA basica)
// Clasifica cada solicitud: decide a que area se deriva y con que prioridad,
// a partir de preguntas de si/no, igual que un sistema experto basado en reglas.
public class ArbolDecision {

    private NodoDecision raiz;

    public ArbolDecision() {
        // Indices de area: 1 Secretaria, 2 Caja, 3 Laboratorio, 4 Bienestar, 5 Coordinacion
        NodoDecision caja = new NodoDecision(
                "Tiene una deuda que bloquea su matricula?",
                new NodoDecision(2, "Urgente"),
                new NodoDecision(2, "Normal"));

        NodoDecision secretaria = new NodoDecision(
                "El tramite vence en las proximas 48 horas?",
                new NodoDecision(1, "Urgente"),
                new NodoDecision(1, "Normal"));

        NodoDecision laboratorio = new NodoDecision(
                "Le impide rendir una evaluacion?",
                new NodoDecision(3, "Urgente"),
                new NodoDecision(3, "Normal"));

        NodoDecision bienestar = new NodoDecision(
                "Es una situacion de salud?",
                new NodoDecision(4, "Urgente"),
                new NodoDecision(4, "Normal"));

        NodoDecision pregunta4 = new NodoDecision(
                "Es sobre salud, becas o apoyo personal?",
                bienestar,
                new NodoDecision(5, "Normal"));

        NodoDecision pregunta3 = new NodoDecision(
                "Es un problema con equipos, aula virtual o accesos al sistema?",
                laboratorio,
                pregunta4);

        NodoDecision pregunta2 = new NodoDecision(
                "Es sobre matricula, notas o certificados?",
                secretaria,
                pregunta3);

        raiz = new NodoDecision(
                "Es sobre pagos, deudas o boletas?",
                caja,
                pregunta2);
    }

    // Recorre el arbol desde la raiz hasta una hoja segun las respuestas
    public NodoDecision clasificar(Scanner entrada) {
        NodoDecision actual = raiz;
        while (!actual.esHoja()) {
            String r;
            do {
                System.out.print(actual.pregunta + " (s/n): ");
                r = entrada.nextLine().trim().toLowerCase();
            } while (!r.equals("s") && !r.equals("n"));
            actual = r.equals("s") ? actual.si : actual.no;
        }
        return actual;
    }

    // Muestra el arbol completo con un recorrido recursivo en preorden
    public void mostrar() {
        System.out.println("\n--- ARBOL DE DECISION ---");
        mostrar(raiz, "", "");
    }

    private void mostrar(NodoDecision nodo, String sangria, String rama) {
        if (nodo == null) {
            return;                                    // caso base
        }
        if (nodo.esHoja()) {
            System.out.println(sangria + rama + "=> " + CargaAreas.AREAS[nodo.area]
                    + " [" + nodo.prioridad + "]");
        } else {
            System.out.println(sangria + rama + nodo.pregunta);
            mostrar(nodo.si, sangria + "   ", "SI: ");  // llamadas recursivas
            mostrar(nodo.no, sangria + "   ", "NO: ");
        }
    }
}
