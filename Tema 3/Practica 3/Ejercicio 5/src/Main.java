import javax.swing.*;
import java.util.*;
//TODO
public class Main {
    public static String[] admitidos = {"perro", "gato", "conejo", "tortuga", "loro"};
    public static ArrayList<String> animalesRescatados = new ArrayList<>();
    public static HashMap<String, String> animalCuidador = new HashMap<>();
    public static Queue<String> colaAdopcion = new LinkedList<>();

    public static void main(String[] args) {
        int opcion = menu();
        switch (opcion) {
            case 1 -> verAceptados();
            case 2 -> anadir();
            case 3 -> asignarCuidador();
        }

    }

    public static int menu() {
        int opcion = Integer.parseInt(JOptionPane.showInputDialog(null, """
                1.- Ver especias aceptadas
                2.- Agregar un nuevo animal al listado de rescatados
                3.- Asignar un cuidador a un animal 
                4.- Pasar un animal a la cola de espera de adopcion
                5.- Adoptar un animal
                6.- Lista de todos los animales y sus cuidadores actuales 
                7.- Salir""", "==MENU==", JOptionPane.QUESTION_MESSAGE));
        return opcion;
    }

    public static void verAceptados() {
        JOptionPane.showMessageDialog(null, "Los animales aceptados son: \n" + Arrays.toString(admitidos), null, JOptionPane.INFORMATION_MESSAGE);
    }

    public static void anadir(){
        String tipo;
        String nombre;
        tipo =JOptionPane.showInputDialog(null, "Introduce el tipo de animal que deseas registrar");
        if (){}
    }

    public static void asignarCuidador(){
        String cuidador = JOptionPane.showInputDialog(null,"Introduce el nombre del cuidador:");
        String animal = JOptionPane.showInputDialog(null,"Introduce el nombre del animal asignado:");
        if (animalesRescatados.contains(animal)){
            animalCuidador.put(animal,cuidador);
            JOptionPane.showMessageDialog(null,"Cuidador asignado correctamente");
        }else {
            JOptionPane.showMessageDialog(null,"No se ha encontrado el animal","ERROR",JOptionPane.ERROR_MESSAGE);
        }
    }
}