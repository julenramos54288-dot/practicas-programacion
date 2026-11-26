import javax.swing.*;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        double[] numeros = new double[10];
        for (int x = 0; x < numeros.length; x++)
            numeros[x] = Double.parseDouble(JOptionPane.showInputDialog(null, "==INTRODUCE UN NUMERO=="));
        Arrays.sort(numeros);
        JOptionPane.showMessageDialog(null, "==NUMERO MAS PEQUEÑO==\n" + numeros[0] + "\n==NUMERO MAS GRANDE==\n" + numeros[9]);
    }
}