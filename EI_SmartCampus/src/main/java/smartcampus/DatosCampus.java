
package smartcampus;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.PriorityQueue;
import java.util.Stack;

public class DatosCampus implements Serializable {

    private static final long serialVersionUID = 1L;

    private ArrayList<Estudiante> estudiantes;
    private PriorityQueue<Solicitud> solicitudes;
    private Stack<Solicitud> historial;
    private ListaSolicitudes registroSolicitudes;
    private CargaAreas carga;

    public DatosCampus(
            ArrayList<Estudiante> estudiantes,
            PriorityQueue<Solicitud> solicitudes,
            Stack<Solicitud> historial,
            ListaSolicitudes registroSolicitudes,
            CargaAreas carga) {

        this.carga = carga;
        this.estudiantes = estudiantes;
        this.solicitudes = solicitudes;
        this.historial = historial;
        this.registroSolicitudes = registroSolicitudes;
    }

    public ArrayList<Estudiante> getEstudiantes() {
        return estudiantes;
    }

    public PriorityQueue<Solicitud> getSolicitudes() {
        return solicitudes;
    }

    public Stack<Solicitud> getHistorial() {
        return historial;
    }

    public CargaAreas getCarga() {
        return carga;
    }

    public ListaSolicitudes getRegistroSolicitudes() {
        return registroSolicitudes;
    }
}
