import javax.swing.*;

public class Main {
    public static int[][] numeros = new int[4][4];
    public static boolean error = false;
    public static int resultado;
    public static void main(String[] args) {

        int opcion;
        try {
            boolean fin=true;
            do {
                error=false;
                resultado=0;
                opcion = menuDeSelecion();
                switch (opcion){
                    case 1 -> rellenarArray();
                    case 2 -> sumaFila();
                    case 7-> fin=false;

                }
            } while (error || fin );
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

    public static void rellenarArray(){
        do {
            try {
                error = false;
                for (int i = 0; i < numeros.length; i++) {
                    for (int j = 0; j < numeros.length; j++) {
                        numeros[i][j] = Integer.parseInt(JOptionPane.showInputDialog(null, "Introduce un numero"));
                    }
                }

            }catch (NumberFormatException e){
                JOptionPane.showMessageDialog(null,"Debes introducir un numero","Error",JOptionPane.ERROR_MESSAGE);
                error=true;
            }catch (Exception e){
                System.out.println(e.getMessage()+e.getClass());
            }
        }while(error);
    }

    public static void sumaFila(){
        do {
            error=false;
            try {
                int pos=0;
                do{
                 pos=Integer.parseInt(JOptionPane.showInputDialog(null,"Introduce el numero de la fila"));
                }while(pos>4 || pos<0);
                for (int i=0;i<numeros.length;i++){
                 resultado+= numeros[pos][i];}
                JOptionPane.showMessageDialog(null,"El resultado es "+resultado,"Resultado", JOptionPane.INFORMATION_MESSAGE);
            }catch (NumberFormatException e){
                JOptionPane.showMessageDialog(null,"Debes introducir un numero","Error",JOptionPane.ERROR_MESSAGE);
                error=true;
            }catch (Exception e){
                System.out.println(e.getMessage()+e.getClass());
                error=true;
            }
        }while (error);

    }
}