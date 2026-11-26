import javax.swing.*;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        String frase = JOptionPane.showInputDialog(null, "==INTRODUCE UNA FRASE==");
        frase=frase.toLowerCase().replace(" ","");
        char[] letras = new char[frase.length() + 1];
        char letraMax = 0;
        for (int i = 0; i < frase.length(); i++) {
            letras[i] = frase.charAt(i);
        }
        Arrays.sort(letras);
        letras[0] = letras[1];
        int cont = 1;
        int cont2 = 1;
        for (int i = 1; i <= letras.length - 1; i++) {
            if (letras[letras.length - i] == letras[letras.length - i - 1]) {
                cont++;
            }else{ cont = 1;}
            if (cont2 < cont) {
                cont2 = cont;
                letraMax = letras[letras.length - i];
            }
        }
        JOptionPane.showMessageDialog(null,"==LETRA MAS REPETIDA==\n"+letraMax);

    }
}