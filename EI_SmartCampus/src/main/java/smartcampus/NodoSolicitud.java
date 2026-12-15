
package smartcampus;

import java.io.Serializable;

public class NodoSolicitud implements Serializable {

    private static final long serialVersionUID = 1L;

    private Solicitud dato;
    private NodoSolicitud siguiente;

    public NodoSolicitud(Solicitud dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    public Solicitud getDato() {
        return dato;
    }

    public NodoSolicitud getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoSolicitud siguiente) {
        this.siguiente = siguiente;
    }
}
