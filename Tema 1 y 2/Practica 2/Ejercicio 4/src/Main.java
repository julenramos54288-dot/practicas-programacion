import javax.swing.JOptionPane;
public class Main {
    public static void main(String[] args) {
        String frase;
        int p1, p2;
        int z=0;
        frase= JOptionPane.showInputDialog(null, "Introduce la frase deseada:");
        p1=Integer.parseInt(JOptionPane.showInputDialog(null,"Introduce la primera posicion)"));
        while(p1>frase.length() || p1<0)
            p1=Integer.parseInt(JOptionPane.showInputDialog(null,"Introduce un numero que este dentro de la capacidad de la frase:"));
        p2=Integer.parseInt(JOptionPane.showInputDialog(null,"Introduce la segunda posicion)"));
        while(p2>frase.length()||p2<p1)
            p2=Integer.parseInt(JOptionPane.showInputDialog(null,"Introduce un numero que este dentro de la capacidad de la frase y sea mayor que la posicion 1:"));
        StringBuilder sb = new StringBuilder(frase.toUpperCase());
        JOptionPane.showMessageDialog(null, sb.substring(p1,p2+1));

    }
}