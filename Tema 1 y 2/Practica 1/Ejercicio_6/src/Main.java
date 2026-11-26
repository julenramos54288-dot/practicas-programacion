
import javax.swing.JOptionPane;
public class Main {
    public static void main(String[] args) {
 String nota = "";

       nota=JOptionPane.showInputDialog("Introduce la nota", nota);
        if( Double.parseDouble(nota) >= 5) {
            JOptionPane.showMessageDialog( null, "Aprobado");
        }else{JOptionPane.showMessageDialog( null, "Suspenso");}

    }
}