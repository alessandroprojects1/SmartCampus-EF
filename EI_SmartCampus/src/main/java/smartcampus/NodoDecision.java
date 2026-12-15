package smartcampus;

// Nodo del arbol de decision.
// Nodo interno: tiene una pregunta y dos ramas (si / no).
// Hoja: tiene la decision final (area de destino y prioridad).
public class NodoDecision {

    String pregunta;
    NodoDecision si;
    NodoDecision no;

    int area;
    String prioridad;

    // Constructor de nodo interno
    public NodoDecision(String pregunta, NodoDecision si, NodoDecision no) {
        this.pregunta = pregunta;
        this.si = si;
        this.no = no;
    }

    // Constructor de hoja
    public NodoDecision(int area, String prioridad) {
        this.area = area;
        this.prioridad = prioridad;
    }

    public boolean esHoja() {
        return si == null && no == null;
    }
}
