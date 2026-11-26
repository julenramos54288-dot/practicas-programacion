
import javax.swing.JOptionPane;
public class Main {
    public static void main(String[] args) {
        
        int dia=Integer.parseInt(JOptionPane.showInputDialog("Introduce el numero del dia correspondiente"));

        switch (dia)
        {
            case 1:
                JOptionPane.showMessageDialog(null,"Lunes");
                break;
            case 2:
                JOptionPane.showMessageDialog(null,"Martes");
                break;
            case 3:
                JOptionPane.showMessageDialog(null, "Miercoles");
                break;
            case 4:
                JOptionPane.showMessageDialog(null, "Jueves");
                break;
            case 5:
                JOptionPane.showMessageDialog(null, "Viernes");
                break;
            case 6:
                JOptionPane.showMessageDialog(null, "Sabado");
                break;
            case 7:
                JOptionPane.showMessageDialog(null, "Domingo");
                break;
            default:
                JOptionPane.showMessageDialog(null, "No es un dia de la semana");
                break;

        }

    }
}