import javax.swing.*;
public class Main {
    public static void main(String[] args) {
        StringBuilder frase =new StringBuilder(JOptionPane.showInputDialog(null,"Introduce la palabra/frase:"));
        int p1;
        p1=Integer.parseInt(JOptionPane.showInputDialog(null,"Introduce la  posicion"));
        while(p1>frase.length() || p1<0)
            p1=Integer.parseInt(JOptionPane.showInputDialog(null,"Introduce un numero que este dentro de la capacidad de la frase:"));
        String palabra=JOptionPane.showInputDialog(null,"Introduce la palabra que desees insertar en esa posicion");
        JOptionPane.showMessageDialog(null,frase.replace(p1,p1,palabra));

    }
}