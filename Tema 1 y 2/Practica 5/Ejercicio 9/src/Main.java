import javax.swing.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
        public class Main {
            public static void main(String[] args) {
                String cadena = JOptionPane.showInputDialog(null, "Introduce tu cadena");
                Pattern pt = Pattern.compile("^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[!-~]).{8,}$");
                Matcher mat = pt.matcher(cadena);
                if (mat.matches()) {
                    System.out.println("SI");
                } else {
                    System.out.println("NO");
                }
            }
        }
