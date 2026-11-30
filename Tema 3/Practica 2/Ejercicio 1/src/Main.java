import javax.swing.*;
import java.util.ArrayList;
import java.util.Collections;


public class Main {
    public static ArrayList<Double> numeros = new ArrayList<>();
    public static boolean error;

    public static void main(String[] args) {
        boolean fin = false;
        rellenarArrayList();
        do {
            int opcion = menu();
            switch (opcion) {
                case 1 -> verMaxMin();
                case 2, 3 -> buscarNumero(opcion);
                case 4 -> cambiarAArray();
                case 5 -> mostrarCantElementos();
                case 6 -> insertarFinal();
                case 7 -> insertarPersonalizado();
                case 8 -> borrarPersonalizado();
                case 9 -> calcularMediaySuma();
                case 10 -> fin = true;
                case 11 -> System.out.println(numeros);
            }
        } while (!fin);
    }

    public static void rellenarArrayList() {
        do {
            error = false;
            try {
                int seguir = 0;
                while (seguir == 0) {
                    numeros.add(Double.parseDouble(JOptionPane.showInputDialog(null, "Introduce un numero")));
                    seguir = JOptionPane.showConfirmDialog(null, "Deseas seguir", "Continuar", JOptionPane.YES_NO_OPTION);
                }

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage() + " " + e.getClass(), "Error", JOptionPane.ERROR_MESSAGE);
                error = true;
            }
        } while (error);
    }

    public static int menu() {
        int opcion = Integer.parseInt(JOptionPane.showInputDialog(null, "==ESCOGE UNA DE LAS OPCIONES==\n" +
                "1- Visualizar el valor maximo y el minimo\n" +
                "2- Solicitar un numero y buscarlo\n" +
                "3- Solicitar un numero, buscarlo y borrarlo\n" +
                "4- Convertir el arrayList en un array\n" +
                "5- Mostrar el numero de elementos que contiene\n" +
                "6- Insertar un nuevo elemento por el final\n" +
                "7- Insertar un nuevo elemento en la posicion deseada\n" +
                "8- Borrar un elemento de una posicion concreta\n" +
                "9- Calcular la suma y la media aritmetica de los valores contenidos\n" +
                "10- Finalizar"));
        return opcion;
    }

    public static void verMaxMin() {
        do {
            error = false;
            try {
                JOptionPane.showMessageDialog(null, "El valor maximo es: " + Collections.max(numeros) + "\n El valor minimo es: " + Collections.min(numeros));
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage() + " " + e.getClass(), "Error", JOptionPane.ERROR_MESSAGE);
                error = true;
            }
        } while (error);
    }

    public static void buscarNumero(int opcion) {
        do {
            error = false;
            try {
                double num = Double.parseDouble(JOptionPane.showInputDialog(null, "Introduce el numero que deseas buscar"));
                if (!numeros.contains(num)) {
                    JOptionPane.showMessageDialog(null, "El numero no se ha encontrado", null, JOptionPane.WARNING_MESSAGE);
                } else if (opcion == 3) {
                    numeros.remove(num);
                    JOptionPane.showMessageDialog(null, "El numero se ha borrado correctamente ");
                } else {
                    JOptionPane.showMessageDialog(null, "El numero se ha encontrado");
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage() + " " + e.getClass(), "Error", JOptionPane.ERROR_MESSAGE);
                error = true;
            }
        } while (error);
    }

    public static void cambiarAArray() {
        Double[] array;
        array = numeros.toArray(new Double[numeros.size()]);
        JOptionPane.showMessageDialog(null, "El ArrayList se ha convertido correctamente");
    }

    public static void mostrarCantElementos() {
        do {
            error = false;
            try {
                if (!numeros.isEmpty()){
                    JOptionPane.showMessageDialog(null,"El numero de elemento que continene el ArrayList es: "+numeros.size());
                }else {
                    JOptionPane.showMessageDialog(null,"El ArrayList esta vacio","Error",JOptionPane.WARNING_MESSAGE);
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage() + " " + e.getClass(), "Error", JOptionPane.ERROR_MESSAGE);
                error = true;
            }
        } while (error);
    }

    public static void insertarFinal(){
        do {
            error = false;
            try {
                double num =Double.parseDouble(JOptionPane.showInputDialog(null,"Introduce el numero que deseas añadir"));
                numeros.addLast(num);
                JOptionPane.showMessageDialog(null, "El numero se ha añadido correctamente");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage() + " " + e.getClass(), "Error", JOptionPane.ERROR_MESSAGE);
                error = true;
            }
        } while (error);
    }

    public static void insertarPersonalizado(){
        do {
            error = false;
            try {
                double num =Double.parseDouble(JOptionPane.showInputDialog(null,"Introduce el numero que deseas añadir"));
                int pos =Integer.parseInt(JOptionPane.showInputDialog(null,"Introduce la posicion deseada"));
                numeros.add(pos,num);
                JOptionPane.showMessageDialog(null, "El numero se ha añadido correctamente");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage() + " " + e.getClass(), "Error", JOptionPane.ERROR_MESSAGE);
                error = true;
            }
        } while (error);
    }

    public static void borrarPersonalizado(){
        do {
            error = false;
            try {
                int pos =Integer.parseInt(JOptionPane.showInputDialog(null,"Introduce la posicion que deseas borrar"));
                numeros.remove(pos);
                JOptionPane.showMessageDialog(null, "El numero se ha borrado correctamente ");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage() + " " + e.getClass(), "Error", JOptionPane.ERROR_MESSAGE);
                error = true;
            }
        } while (error);
    }

    public static void calcularMediaySuma(){
        do {
            error = false;
            try {
                int suma = 0;
                for(double num: numeros) {
                    suma += num;
                }
                double media=suma/(numeros.toArray().length);
                JOptionPane.showMessageDialog(null,"La suma de los todos los valores es: "+ suma+"\n La media de todos los valores es: "+media);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage() + " " + e.getClass(), "Error", JOptionPane.ERROR_MESSAGE);
                error = true;
            }
        } while (error);
    }
}