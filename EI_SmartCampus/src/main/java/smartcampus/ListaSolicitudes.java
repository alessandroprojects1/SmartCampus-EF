
package smartcampus;

import java.io.Serializable;

public class ListaSolicitudes implements Serializable {

    private static final long serialVersionUID = 1L;

    private NodoSolicitud inicio;

    public ListaSolicitudes() {
        inicio = null;
    }

    public boolean existe(String codigo) {
        NodoSolicitud actual = inicio;

        while (actual != null) {
            if (actual.getDato().getCodigo().equalsIgnoreCase(codigo)) {
                return true;
            }
            actual = actual.getSiguiente();
        }

        return false;
    }

    public void agregar(Solicitud solicitud) {
        if (existe(solicitud.getCodigo())) {
            return;
        }

        NodoSolicitud nuevo = new NodoSolicitud(solicitud);

        if (inicio == null) {
            inicio = nuevo;
        } else {
            NodoSolicitud actual = inicio;

            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }

            actual.setSiguiente(nuevo);
        }
    }

    public void mostrar() {
        if (inicio == null) {
            System.out.println("No hay solicitudes registradas.");
            return;
        }

        NodoSolicitud actual = inicio;

        while (actual != null) {
            actual.getDato().mostrarDatos();
            actual = actual.getSiguiente();
        }
    }

    public int contar() {
        int cantidad = 0;
        NodoSolicitud actual = inicio;

        while (actual != null) {
            cantidad++;
            actual = actual.getSiguiente();
        }

        return cantidad;
    }

    public void buscar(String codigo) {
        NodoSolicitud actual = inicio;

        while (actual != null) {
            if (actual.getDato().getCodigo().equalsIgnoreCase(codigo)) {
                System.out.println("Solicitud encontrada:");
                actual.getDato().mostrarDatos();
                return;
            }

            actual = actual.getSiguiente();
        }

        System.out.println("Solicitud no encontrada.");
    }

    public void eliminar(String codigo) {
        if (inicio == null) {
            System.out.println("La lista esta vacia.");
            return;
        }

        if (inicio.getDato().getCodigo().equalsIgnoreCase(codigo)) {
            inicio = inicio.getSiguiente();
            System.out.println("Solicitud eliminada.");
            return;
        }

        NodoSolicitud actual = inicio;

        while (actual.getSiguiente() != null) {
            if (actual.getSiguiente().getDato()
                    .getCodigo().equalsIgnoreCase(codigo)) {

                actual.setSiguiente(actual.getSiguiente().getSiguiente());
                System.out.println("Solicitud eliminada.");
                return;
            }

            actual = actual.getSiguiente();
        }

        System.out.println("Solicitud no encontrada.");
    }
    public java.util.ArrayList<Solicitud> obtenerTodas() {
    java.util.ArrayList<Solicitud> lista = new java.util.ArrayList<>();

    NodoSolicitud actual = inicio;

    while (actual != null) {
        lista.add(actual.getDato());
        actual = actual.getSiguiente();
    }

    return lista;
}
}
