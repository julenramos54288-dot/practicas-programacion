import javax.swing.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class Main {
    public static void main(String[] args) {

        String cadena = JOptionPane.showInputDialog(null, "Introduce tu cadena");
        Pattern pt = Pattern.compile("^(([1-9]|1[0-9]|2[0-8])/([1-9]|1[0-2])|(29|30)/([13-9]|1[0-2])|31/([13578]|1[02]))/[0-9]{4}$");
        Matcher mat = pt.matcher(cadena);
        if (mat.matches()) {
            System.out.println("SI");
        } else {
            System.out.println("NO");
        }
    }
}