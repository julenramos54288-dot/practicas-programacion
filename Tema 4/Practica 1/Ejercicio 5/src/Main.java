import javax.swing.*;

public class Main {
    public static void main(String[] args) {

    }
    public static int menu(){
        int opc=Integer.parseInt(JOptionPane.showInputDialog(null, """
                ----------Menu----------
                1. Alquilar libro
                2. Devolver libro
                3. Ver datos disponibles
                4. Salir"""));
        return opc;
    }
}