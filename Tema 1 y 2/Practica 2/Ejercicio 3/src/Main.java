import javax.swing.JOptionPane;

public class Main {
    public static String frase;
    public static char letra;
    public static int cont;
    public static void main(String[] args) {
        frase = JOptionPane.showInputDialog(null, "Introduce la frase que desees analizar :");
        letra = JOptionPane.showInputDialog(null, "Introduce la letra que desees contar:").charAt(0);
        contarLetra();
        JOptionPane.showMessageDialog(null, frase+" tiene "+cont+" veces la letra "+letra);
    }

    public static int contarLetra(){
        for (int i=0;i<frase.length();i++){
            if (frase.charAt(i) == letra)
                cont++;
        }
        return cont;
    }
}