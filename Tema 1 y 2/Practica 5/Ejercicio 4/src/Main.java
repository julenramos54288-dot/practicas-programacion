import javax.swing.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {
        String cadena = JOptionPane.showInputDialog(null, "Introduce tu email");
        Pattern pt = Pattern.compile("^\\w+@\\D+(.com|.es|.net|.org|.ru|.gov|.eus)$");
        Matcher mat = pt.matcher(cadena);
        if (mat.matches()) {
            System.out.println("SI");
        } else {
            System.out.println("NO");
        }
    }
}