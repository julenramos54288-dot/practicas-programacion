import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        int n;
        int res = 0;
        int impar = 1;

        n = Integer.parseInt(JOptionPane.showInputDialog(null, "Introduce el número al que deseas hacer el cuadrado"));

        for (int i = 1; i <= n; i++) {
            res += impar;
            impar += 2;
        }
        JOptionPane.showMessageDialog(null, "El cuadrado de " + n + " es " + res);
    }
}
