package smartcampus;

import java.io.Serializable;
import java.util.Comparator;

// Ordena la cola: primero las urgentes y, dentro de la misma prioridad,
// por orden de llegada (FIFO). Es Serializable para poder guardarse en archivo.
public class ComparadorSolicitud implements Comparator<Solicitud>, Serializable {

    private static final long serialVersionUID = 1L;

    @Override
    public int compare(Solicitud a, Solicitud b) {
        int pa = a.getPrioridad().equalsIgnoreCase("Urgente") ? 0 : 1;
        int pb = b.getPrioridad().equalsIgnoreCase("Urgente") ? 0 : 1;
        if (pa != pb) {
            return Integer.compare(pa, pb);
        }
        return Long.compare(a.getLlegada(), b.getLlegada());
    }
}
