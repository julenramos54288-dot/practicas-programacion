import javax.swing.JOptionPane;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        String frase;
        int contador=0;
    frase=JOptionPane.showInputDialog(null, "Introduce la frase que desees");
    frase.toLowerCase();

    for (int i=0; i <frase.length();i++)
    {
        int z= frase.charAt(i);
    if(z=='a'||z=='e'||z=='i'||z=='o'||z=='u')
        contador++;
    }
    JOptionPane.showMessageDialog(null,"la frase/palabra introducida tiene "+contador+" vocales");
    }
}