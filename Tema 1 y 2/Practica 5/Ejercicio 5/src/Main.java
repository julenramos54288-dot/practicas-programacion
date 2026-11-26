import javax.swing.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {
        String cadena = JOptionPane.showInputDialog(null, "Introduce tu numero de tarjeta");
        Pattern pt = Pattern.compile("^(\\d{4}-){3}[0-9]{4}$|^(\\d{4}\\s){3}[0-9]{4}$");
        Matcher mat = pt.matcher(cadena);
        if (mat.matches()) {
            System.out.println("SI");
        } else {
            System.out.println("NO");
        }
    }
}