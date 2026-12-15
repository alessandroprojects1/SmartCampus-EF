
package smartcampus;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.PriorityQueue;
import java.util.Stack;
import java.util.Iterator;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        ComparadorSolicitud comparador = new ComparadorSolicitud();

        DatosCampus datos = ArchivoDatos.cargar();

        ArrayList<Estudiante> estudiantes;
        PriorityQueue<Solicitud> solicitudes;
        Stack<Solicitud> historial;
        ListaSolicitudes registroSolicitudes;
        CargaAreas carga;

        GrafoCampus grafo = new GrafoCampus();
        ArbolDecision arbol = new ArbolDecision();

        if (datos == null) {
            estudiantes = new ArrayList<>();
            solicitudes = new PriorityQueue<>(comparador);
            historial = new Stack<>();
            registroSolicitudes = new ListaSolicitudes();
            carga = new CargaAreas();
        } else {
            estudiantes = datos.getEstudiantes();
            solicitudes = new PriorityQueue<>(comparador);
            solicitudes.addAll(datos.getSolicitudes());
            historial = datos.getHistorial();
            registroSolicitudes = datos.getRegistroSolicitudes();
            carga = datos.getCarga() != null ? datos.getCarga() : new CargaAreas();
        }

        int opcion;

        do {
            System.out.println("\n========== SMART CAMPUS ==========");
            System.out.println("1. Registrar estudiante");
            System.out.println("2. Registrar solicitud (clasificada por arbol de decision)");
            System.out.println("3. Ver estudiantes");
            System.out.println("4. Ver solicitudes pendientes");
            System.out.println("5. Atender siguiente solicitud (con ruta al area)");
            System.out.println("6. Ver historial");
            System.out.println("7. Buscar estudiante");
            System.out.println("8. Eliminar estudiante");
            System.out.println("9. Ordenar estudiantes (Merge Sort)");
            System.out.println("10. Ver estadisticas");
            System.out.println("11. Buscar estudiante recursivamente");
            System.out.println("12. Ver lista enlazada");
            System.out.println("13. Contar solicitudes");
            System.out.println("14. Buscar solicitud");
            System.out.println("15. Eliminar solicitud");
            System.out.println("16. Ver reporte de solicitudes");
            System.out.println("17. Guardar datos");
            System.out.println("18. Ver carga por area y dia (matriz)");
            System.out.println("19. Ver ruta hacia un area (BFS y A*)");
            System.out.println("20. Ver mapa y verificar conectividad (DFS)");
            System.out.println("21. Ver arbol de decision");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");

            if (entrada.hasNextInt()) {
                opcion = entrada.nextInt();
                entrada.nextLine();
            } else {
                System.out.println("Debes ingresar un numero.");
                entrada.nextLine();
                opcion = -1;
            }

            switch (opcion) {

                case 1: {
                    System.out.println("\n--- REGISTRAR ESTUDIANTE ---");

                    System.out.print("Nombre: ");
                    String nombre = entrada.nextLine().trim();

                    System.out.print("Codigo: ");
                    String codigo = entrada.nextLine().trim();

                    System.out.print("Carrera: ");
                    String carrera = entrada.nextLine().trim();

                    boolean existe = false;

                    for (Estudiante e : estudiantes) {
                        if (e.getCodigo().equalsIgnoreCase(codigo)) {
                            existe = true;
                            break;
                        }
                    }

                    if (nombre.isEmpty() || codigo.isEmpty()
                            || carrera.isEmpty()) {
                        System.out.println("No dejes campos vacios.");
                    } else if (existe) {
                        System.out.println("El estudiante ya existe.");
                    } else {
                        estudiantes.add(new Estudiante(nombre, codigo, carrera));
                        System.out.println("Estudiante registrado correctamente.");
                    }
                    break;
                }

                case 2: {
                    System.out.println("\n--- REGISTRAR SOLICITUD ---");

                    System.out.print("Codigo del estudiante: ");
                    String codigoEstudiante = entrada.nextLine().trim();

                    Estudiante encontrado = null;

                    for (Estudiante e : estudiantes) {
                        if (e.getCodigo().equalsIgnoreCase(codigoEstudiante)) {
                            encontrado = e;
                            break;
                        }
                    }

                    if (encontrado == null) {
                        System.out.println("Estudiante no encontrado.");
                        break;
                    }

                    System.out.print("Codigo de solicitud: ");
                    String codigoSolicitud = entrada.nextLine().trim();

                    if (codigoSolicitud.isEmpty()
                            || registroSolicitudes.existe(codigoSolicitud)) {
                        System.out.println("Codigo vacio o ya registrado.");
                        break;
                    }

                    System.out.print("Descripcion: ");
                    String descripcion = entrada.nextLine().trim();

                    if (descripcion.isEmpty()) {
                        System.out.println("La descripcion no puede estar vacia.");
                        break;
                    }

                    System.out.println("Responda para clasificar la solicitud:");
                    NodoDecision decision = arbol.clasificar(entrada);

                    Solicitud nueva = new Solicitud(
                            codigoSolicitud,
                            encontrado.getNombre(),
                            descripcion,
                            decision.prioridad,
                            decision.area
                    );

                    System.out.println("Derivada a: " + CargaAreas.AREAS[decision.area]
                            + " | Prioridad: " + decision.prioridad);

                    carga.registrar(decision.area, CargaAreas.diaActual());
                    solicitudes.add(nueva);
                    registroSolicitudes.agregar(nueva);

                    System.out.println("Solicitud registrada correctamente.");
                    break;
                }

                case 3: {
                    System.out.println("\n--- ESTUDIANTES ---");

                    if (estudiantes.isEmpty()) {
                        System.out.println("No hay estudiantes.");
                    } else {
                        for (Estudiante e : estudiantes) {
                            e.mostrarDatos();
                        }
                    }
                    break;
                }

                case 4: {
                    System.out.println("\n--- SOLICITUDES PENDIENTES ---");

                    if (solicitudes.isEmpty()) {
                        System.out.println("No hay solicitudes pendientes.");
                    } else {
                        PriorityQueue<Solicitud> copia =
                                new PriorityQueue<>(solicitudes);

                        while (!copia.isEmpty()) {
                            copia.poll().mostrarDatos();
                        }
                    }
                    break;
                }

                case 5: {
                    System.out.println("\n--- ATENDER SOLICITUD ---");

                    if (solicitudes.isEmpty()) {
                        System.out.println("No hay solicitudes pendientes.");
                    } else {
                        Solicitud atendida = solicitudes.poll();
                        atendida.setEstado("Atendida");
                        historial.push(atendida);

                        System.out.println("Solicitud atendida:");
                        atendida.mostrarDatos();
                        System.out.println("Ruta para el estudiante desde Mesa de Partes:");
                        grafo.rutaAEstrella(0, atendida.getArea());
                    }
                    break;
                }

                case 6: {
                    System.out.println("\n--- HISTORIAL ---");

                    if (historial.isEmpty()) {
                        System.out.println("No hay solicitudes atendidas.");
                    } else {
                        for (int i = historial.size() - 1; i >= 0; i--) {
                            historial.get(i).mostrarDatos();
                        }
                    }
                    break;
                }

                case 7: {
                    System.out.print("Codigo del estudiante: ");
                    String codigo = entrada.nextLine();

                    boolean encontrado = false;

                    for (Estudiante e : estudiantes) {
                        if (e.getCodigo().equalsIgnoreCase(codigo)) {
                            e.mostrarDatos();
                            encontrado = true;
                            break;
                        }
                    }

                    if (!encontrado) {
                        System.out.println("Estudiante no encontrado.");
                    }
                    break;
                }

                case 8: {
                    System.out.print("Codigo del estudiante a eliminar: ");
                    String codigo = entrada.nextLine();

                    boolean tieneSolicitudes = false;

                    for (Solicitud s : registroSolicitudesSolicitudes(registroSolicitudes)) {
                        if (s.getEstudiante().equalsIgnoreCase(
                                buscarNombre(estudiantes, codigo))) {
                            tieneSolicitudes = true;
                            break;
                        }
                    }

                    if (tieneSolicitudes) {
                        System.out.println("No se puede eliminar: tiene solicitudes registradas.");
                    } else {
                        boolean eliminado = estudiantes.removeIf(
                                e -> e.getCodigo().equalsIgnoreCase(codigo));

                        System.out.println(eliminado
                                ? "Estudiante eliminado."
                                : "Estudiante no encontrado.");
                    }
                    break;
                }

                case 9: {
                    Ordenamiento.mergeSort(estudiantes, 0, estudiantes.size() - 1);

                    System.out.println("Estudiantes ordenados:");

                    for (Estudiante e : estudiantes) {
                        e.mostrarDatos();
                    }
                    break;
                }

                case 10: {
                    System.out.println("\n--- ESTADISTICAS ---");
                    System.out.println("Estudiantes: " + estudiantes.size());
                    System.out.println("Solicitudes pendientes: " + solicitudes.size());
                    System.out.println("Solicitudes atendidas: " + historial.size());
                    System.out.println("Solicitudes registradas: "
                            + registroSolicitudes.contar());
                    break;
                }

                case 11: {
                    System.out.print("Codigo del estudiante: ");
                    String codigo = entrada.nextLine();

                    int posicion = buscarRecursivo(estudiantes, codigo, 0);

                    if (posicion == -1) {
                        System.out.println("Estudiante no encontrado.");
                    } else {
                        estudiantes.get(posicion).mostrarDatos();
                    }
                    break;
                }

                case 12: {
                    registroSolicitudes.mostrar();
                    break;
                }

                case 13: {
                    System.out.println("Total de solicitudes: "
                            + registroSolicitudes.contar());
                    break;
                }

                case 14: {
                    System.out.print("Codigo de solicitud: ");
                    String codigo = entrada.nextLine();
                    registroSolicitudes.buscar(codigo);
                    break;
                }

                case 15: {
                    System.out.print("Codigo de solicitud a eliminar: ");
                    String codigo = entrada.nextLine();

                    if (!registroSolicitudes.existe(codigo)) {
                        System.out.println("Solicitud no encontrada.");
                    } else {
                        solicitudes.removeIf(
                                s -> s.getCodigo().equalsIgnoreCase(codigo));

                        historial.removeIf(
                                s -> s.getCodigo().equalsIgnoreCase(codigo));

                        registroSolicitudes.eliminar(codigo);
                    }
                    break;
                }

                case 16: {
                    int urgentes = 0;
                    int normales = 0;

                    for (Solicitud s : registroSolicitudesSolicitudes(
                            registroSolicitudes)) {
                        if (s.getPrioridad().equalsIgnoreCase("Urgente")) {
                            urgentes++;
                        } else {
                            normales++;
                        }
                    }

                    System.out.println("\n--- REPORTE GENERAL ---");
                    System.out.println("Total: " + registroSolicitudes.contar());
                    System.out.println("Pendientes: " + solicitudes.size());
                    System.out.println("Atendidas: " + historial.size());
                    System.out.println("Prioridad urgente: " + urgentes);
                    System.out.println("Prioridad normal: " + normales);
                    break;
                }

                case 17: {
                    guardarTodo(estudiantes, solicitudes, historial,
                            registroSolicitudes, carga);
                    break;
                }

                case 18: {
                    carga.mostrarReporte();
                    break;
                }

                case 19: {
                    System.out.println("\nAreas de atencion:");
                    for (int i = 1; i < CargaAreas.AREAS.length; i++) {
                        System.out.println(i + ". " + CargaAreas.AREAS[i]);
                    }
                    System.out.print("Seleccione el area de destino: ");
                    String texto = entrada.nextLine().trim();
                    int destino;
                    try {
                        destino = Integer.parseInt(texto);
                    } catch (NumberFormatException e) {
                        destino = -1;
                    }
                    if (destino < 1 || destino >= CargaAreas.AREAS.length) {
                        System.out.println("Area no valida.");
                    } else {
                        grafo.rutaMenosTramos(0, destino);
                        grafo.rutaAEstrella(0, destino);
                    }
                    break;
                }

                case 20: {
                    grafo.mostrar();
                    System.out.println("Todas las areas estan conectadas? "
                            + (grafo.estaConectado() ? "Si" : "No"));
                    break;
                }

                case 21: {
                    arbol.mostrar();
                    break;
                }

                case 0: {
                    guardarTodo(estudiantes, solicitudes, historial,
                            registroSolicitudes, carga);
                    System.out.println("Saliendo de Smart Campus...");
                    break;
                }

                default:
                    System.out.println("Opcion no valida.");
                    break;
            }

        } while (opcion != 0);

        entrada.close();
    }

    public static void guardarTodo(
            ArrayList<Estudiante> estudiantes,
            PriorityQueue<Solicitud> solicitudes,
            Stack<Solicitud> historial,
            ListaSolicitudes registroSolicitudes,
            CargaAreas carga) {

        DatosCampus datos = new DatosCampus(
                estudiantes, solicitudes, historial, registroSolicitudes, carga);

        ArchivoDatos.guardar(datos);
    }

    public static int buscarRecursivo(
            ArrayList<Estudiante> estudiantes,
            String codigo,
            int indice) {

        if (indice >= estudiantes.size()) {
            return -1;
        }

        if (estudiantes.get(indice).getCodigo().equalsIgnoreCase(codigo)) {
            return indice;
        }

        return buscarRecursivo(estudiantes, codigo, indice + 1);
    }

    public static String buscarNombre(
            ArrayList<Estudiante> estudiantes, String codigo) {

        for (Estudiante e : estudiantes) {
            if (e.getCodigo().equalsIgnoreCase(codigo)) {
                return e.getNombre();
            }
        }

        return "";
    }

    public static ArrayList<Solicitud> registroSolicitudesSolicitudes(
            ListaSolicitudes lista) {

        return lista.obtenerTodas();
    }
}
