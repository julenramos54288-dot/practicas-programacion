import javax.swing.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String cadena = JOptionPane.showInputDialog(null, "Introduce tu cadena");
        Pattern pt = Pattern.compile("[a-zA-Z](\\w)*.{3,15}$");
        Matcher mat = pt.matcher(cadena);
        if (mat.matches()) {
            System.out.println("SI");
        } else {
            System.out.println("NO");
    }
}
}