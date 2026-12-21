import javax.swing.*;
import java.util.HashMap;
import java.util.Map;
import static jdk.jfr.internal.EventWriterKey.getKey;
//TODO
public class Main {
    public static Map<String, Integer> telefonos = new HashMap<>();

    public static void main(String[] args) {
        boolean error;
        do {
            error = false;
            try {
                int opcion = menu();
                switch (opcion) {
                    case 1 -> anadirNumero();
                    case 2 -> borrarNumero();
                }

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage() + " " + e.getClass(), "Error", JOptionPane.ERROR_MESSAGE);
                error = true;
            }
        } while (error);
    }

    public static int menu() {
        int opcion;
        do {
            opcion = Integer.parseInt(JOptionPane.showInputDialog(null, """
                    1.- Anadir un nuevo nuumero.
                    2.- Borrar un numero.
                    3.- Buscar un numero.
                    4.- Borrar por nombre.
                    5.- Buscar por nombre.
                    6.- Salir""", "==MENU==", JOptionPane.QUESTION_MESSAGE));
        } while (opcion < 1 || opcion > 6);
        return opcion;
    }

    public static void anadirNumero() {
        String nombre;
        int telefono;
        String tlfn;
        do {
            nombre = JOptionPane.showInputDialog(null, "Introduce el nombre");
        } while (nombre.isBlank());
        do {
            tlfn = JOptionPane.showInputDialog(null, "Introduce el numero de telefono sin espacios");
        } while (!tlfn.matches("^[0-9]{9}$"));
        telefono = Integer.parseInt(tlfn);
        telefonos.put(nombre, telefono);
    }

    public static void borrarNumero(){
        int objetivo=Integer.parseInt(JOptionPane.showInputDialog(null,"Introduce el telefono que desees buscar:"));
        if(telefonos.containsValue(objetivo)){
            String clave = getKey(objetivo);
            telefonos.remove(objetivo);
            JOptionPane.showInputDialog(null,"El numero se ha borrado correctamenete ");
        }
    }
}