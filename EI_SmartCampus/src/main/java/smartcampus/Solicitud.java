
package smartcampus;

import java.io.Serializable;

public class Solicitud implements Serializable {

    private static final long serialVersionUID = 1L;

    private String codigo;
    private String estudiante;
    private String descripcion;
    private String estado;
    private String prioridad;
    private long llegada;
    private int area;       // area de destino decidida por el arbol de decision   // momento de registro, para respetar el orden de llegada

    public Solicitud(String codigo, String estudiante, String descripcion) {
        this(codigo, estudiante, descripcion, "Normal");
    }

    public Solicitud(String codigo, String estudiante,
                     String descripcion, String prioridad) {
        this(codigo, estudiante, descripcion, prioridad, 5);
    }

    public Solicitud(String codigo, String estudiante,
                     String descripcion, String prioridad, int area) {
        this.area = area;
        this.codigo = codigo;
        this.estudiante = estudiante;
        this.descripcion = descripcion;
        this.prioridad = prioridad;
        this.estado = "Pendiente";
        this.llegada = System.currentTimeMillis();
    }

    public String getCodigo() {
        return codigo;
    }

    public String getEstudiante() {
        return estudiante;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getEstado() {
        return estado;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public int getArea() {
        return area;
    }

    public long getLlegada() {
        return llegada;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void mostrarDatos() {
        System.out.println("------------------------------");
        System.out.println("Codigo: " + codigo);
        System.out.println("Estudiante: " + estudiante);
        System.out.println("Descripcion: " + descripcion);
        System.out.println("Area: " + CargaAreas.AREAS[area]);
        System.out.println("Prioridad: " + prioridad);
        System.out.println("Estado: " + estado);
        System.out.println("------------------------------");
    }
}
