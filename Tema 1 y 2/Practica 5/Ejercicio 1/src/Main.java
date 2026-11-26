import javax.swing.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {
String codigoPostal =JOptionPane.showInputDialog(null,"Introduce tu codigo postal");
        Pattern pt=Pattern.compile("^[0-9]{5}$");
        Matcher mat= pt.matcher(codigoPostal);
        if (mat.matches ()) {
             System.out.println("SI");
             } else {
             System.out.println("NO");
             }
    }
}