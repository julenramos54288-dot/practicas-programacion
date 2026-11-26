import javax.swing.*;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
    int cant= Integer.parseInt(JOptionPane.showInputDialog(null,"==CANTIDAD DE NUMEROS DESEADA=="));
    int[] numeros= new int[cant];
    for(int i = 0; i<cant ; i++){
        numeros[i]= (int)(Math.random()*100);
    }
        JOptionPane.showMessageDialog(null,"==LISTA COMPLETA==\n"+Arrays.toString(numeros));
        JOptionPane.showMessageDialog(null,"==SUMA TOTAL==\n"+Arrays.stream(numeros).sum());
    }
}