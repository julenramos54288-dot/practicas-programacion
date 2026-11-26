import javax.swing.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {
        String cadena = JOptionPane.showInputDialog(null, "Introduce tu numero de telefono");
        Pattern pt = Pattern.compile("\\+34\\s\\d{3}\\s\\d{3}\\s\\d{3}|\\d{3}-\\d{3}-\\d{3}$");
        Matcher mat = pt.matcher(cadena);
        if (mat.matches()) {
            System.out.println("SI");
        } else {
            System.out.println("NO");
        }
    }
}