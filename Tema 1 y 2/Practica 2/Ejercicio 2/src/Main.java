import javax.swing.JOptionPane;
public class Main {
    public static void main(String[] args) {
        StringBuilder frase= new StringBuilder(JOptionPane.showInputDialog("Introduce la frase deseada"));
     frase.reverse();
     JOptionPane.showMessageDialog(null, frase);
    }
}