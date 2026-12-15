
package smartcampus;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;

public class ArchivoDatos {

    private static final String ARCHIVO = "smartcampus.dat";

    public static void guardar(DatosCampus datos) {
        try (ObjectOutputStream salida =
                new ObjectOutputStream(new FileOutputStream(ARCHIVO))) {

            salida.writeObject(datos);
            System.out.println("Datos guardados correctamente.");

        } catch (IOException e) {
            System.out.println("Error al guardar los datos: " + e.getMessage());
        }
    }

    public static DatosCampus cargar() {
        try (ObjectInputStream entrada =
                new ObjectInputStream(new FileInputStream(ARCHIVO))) {

            return (DatosCampus) entrada.readObject();

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Iniciando Smart Campus con datos nuevos.");
            return null;
        }
    }
}
