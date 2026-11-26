import javax.swing.*;

public class Main {
    public static int[][][][] numeros = new int[4][4][4][4];
    public static boolean error = false;
    public static void main(String[] args) {

        int opcion;
        try {
            do {
                error=false;
                opcion = menuDeSelecion();
                switch (opcion){
                    case 1 ->sumaFila();
                    case 2 ->
                }
            } while (error);
        } catch (Exception e) {
            System.out.println(e.getMessage() + e.getClass());
            error = true;
        }
    }

    public static int menuDeSelecion() {
       int opcion=0;
       do {
           error=false;
           try {
               opcion = Integer.parseInt(JOptionPane.showInputDialog(null, "==ESCOGE UNA OPCION==\n" +
                       "1.- Rellenar el array\n" +
                       "2.- Sumar una fila\n" +
                       "3.- Sumar una columna\n" +
                       "4.- Sumar la diagonal principal\n" +
                       "5.- Sumar la diagonal invertida\n" +
                       "6.- Calcular la media de todos los valores\n" +
                       "7.- Salir"));

           } catch (NumberFormatException e) {
               JOptionPane.showMessageDialog(null, "Debes introducir un numero", "ERROR", JOptionPane.ERROR_MESSAGE);
               error=true;
           }
       }while (error);
       return opcion;
    }

    public static void sumaFila(){
        do {
            error=false;

        }while (error);

    }
}