import javax.swing.*;
import java.util.Arrays;
import static java.util.Arrays.binarySearch;

public class Main {
    public static void main(String[] args) {
        String[] meses = {"enero", "febrero", "marzo", "abril", "mayo", "junio", "julio", "agosto", "septiembre", "octubre", "noviembre", "diciembre"};
        String mes= JOptionPane.showInputDialog(null, "Escribe un mes:");
       Arrays.sort(meses);
       if(binarySearch(meses,mes)>=0)
           JOptionPane.showMessageDialog(null,"==MES CORRECTO==");
       else
           JOptionPane.showMessageDialog(null,"==MES INCORRECTO==");
    }
}