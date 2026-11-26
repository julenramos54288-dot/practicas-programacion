import javax.swing.*;
import java.util.Locale;
import java.util.jar.JarEntry;

public class Main {
    public static void main(String[] args) {
        char[] letras = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'ñ', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};
        int pos = 0;
        StringBuilder cadena = new StringBuilder("");
        boolean error;
        do {
            error=false;
            try {
                do {
                    pos = Integer.parseInt(JOptionPane.showInputDialog(null, "==POSICION DE LA LETRA=="));
                    if (pos != -1) {
                        boolean mayus = JOptionPane.showConfirmDialog(null, "Es la letra mayuscula?", null, JOptionPane.YES_NO_OPTION) == JOptionPane.YES_NO_OPTION;
                        if (mayus) {
                            String letra = String.valueOf(letras[pos]);
                            cadena.append(letra.toUpperCase());
                        } else {
                            cadena.append(letras[pos]);
                        }
                    }
                } while (pos != -1);
                JOptionPane.showMessageDialog(null, cadena);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "No esta permitido dejar el campo vacio, si deseas finalizar el program introduce -1");
                error = true;
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage() + " " + e.getClass());
                error=true;     
            }
        }while(error);
    }
}