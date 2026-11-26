import javax.swing.*;
public class Main {
    public static void main(String[] args) {
        StringBuilder frase =new StringBuilder(JOptionPane.showInputDialog(null,"Introduce la palabra/frase:"));
        int p1;
        p1=Integer.parseInt(JOptionPane.showInputDialog(null,"Introduce la  posicion que desees borrar"));
        while(p1>frase.length() || p1<0)
            p1=Integer.parseInt(JOptionPane.showInputDialog(null,"Introduce un numero que este dentro de la capacidad de la frase:"));
        JOptionPane.showMessageDialog(null,frase.deleteCharAt(p1-1));
    }
}