import javax.swing.*;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;


public class Main {
    public static Deque<String> libros;

    public static void main(String[] args){
        libros = new ArrayDeque<>();
        boolean seguir = true;
        do {
            try {
                int opcion = menu();
                switch (opcion) {
                    case 1 -> anadirLibro();
                    case 2 -> consultaLibro();
                    case 3 -> retirarLibro();
                    case 4 -> mostrarLibros();
                    case 5 -> pilaVacia();
                    case 6 -> seguir = false;
                }
            } catch (NullPointerException e) {
                JOptionPane.showMessageDialog(null, "Para salir del programa escoja la opcion 6 de l menu", "ERROR", JOptionPane.ERROR_MESSAGE);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "No puede dejar el campo vacio", "ERROR", JOptionPane.ERROR_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage() + " " + e.getClass(), "ERROR", JOptionPane.ERROR_MESSAGE);
            }
        } while (seguir);
    }

    public static int menu(){
        int opcion;
        do {
            opcion = Integer.parseInt(JOptionPane.showInputDialog(null, """
                    Escoje un aopcion:
                    1.- Añadir un libro a la pila
                    2.- Consultar el libro de la parte superior
                    3.- Retirar el libro de la parte superior
                    4.- Mostrar todos los libros en la pila
                    5.- Verificar si hay libros
                    6.- Salir""", "Menu", JOptionPane.QUESTION_MESSAGE));
            return opcion;
        } while (opcion < 1 && opcion > 7);
    }

    public static void anadirLibro() {
        String titulo = JOptionPane.showInputDialog(null, "Introduce el titulo del libro:");
        if(!titulo.isBlank() && !titulo.isEmpty() && !libros.contains(titulo)) {
            libros.push(titulo);
        }else {
            JOptionPane.showMessageDialog(null,"El libro no se pudo añadir","ERROR",JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void consultaLibro() {
        if (!libros.isEmpty()) {
            JOptionPane.showMessageDialog(null, "El libro de la parte superior es " + libros.peek());
        } else {
            JOptionPane.showMessageDialog(null, "La pila no contiene nigun libro", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void retirarLibro() {
        if (!libros.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Se ha retirado correctamente el libro " + libros.poll());
        } else {
            JOptionPane.showMessageDialog(null, "La pila no contiene ningun libro que eliminar", "ERROR", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void mostrarLibros() {
        if (!libros.isEmpty()) {
            StringBuilder lista = new StringBuilder("Lista de todos los libros\n");
            Queue<String> temp = new ArrayDeque<>();
            while (!libros.isEmpty()) {
                lista.append(libros.peek()).append("\n");
                temp.add(libros.poll());

            }
            while (!temp.isEmpty()) {
                libros.add(temp.poll());
            }
            JOptionPane.showMessageDialog(null, lista);
        }else {
            JOptionPane.showMessageDialog(null,"La lista de libros esta vacia","ERROR",JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void pilaVacia() {
        if (libros.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay libros en la pila");
        } else {
            JOptionPane.showMessageDialog(null, "La pila contiene libros");
        }
    }
}