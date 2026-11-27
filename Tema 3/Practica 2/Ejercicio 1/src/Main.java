import javax.swing.*;
import java.util.ArrayList;
import java.util.Iterator;

public class Main {
    public static ArrayList<Double> numeros =new ArrayList<>();

    public static void main(String[] args) {
        rellenarArrayList();
        int opcion = menu();
        switch (opcion) {
            case 1 -> verMaxMin();

        }
    }

    public static void rellenarArrayList(){
        Iterator <Double > numerosIterator = numeros.iterator ();
        while (numerosIterator.hasNext()){
           numeros.add(Double.parseDouble(JOptionPane.showInputDialog(null,"Introduce un numero")));
        }
    }

    public static int menu(){
        int opcion= Integer.parseInt(JOptionPane.showInputDialog(null,"==ESCOGE UNA DE LAS OPCIONES==\n" +
                "1- Visualizar el valor maximo y el minimo\n"+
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

    public static void verMaxMin() {}
}