import javax.swing.JOptionPane;
public class Main {
    public static void main(String[] args) {


int nota=Integer.parseInt(JOptionPane.showInputDialog("Introduce la nota obtenida"));

switch (nota)
{
    case 0:case 1: case 2: case 3:
        JOptionPane.showMessageDialog(null,"Muy deficiente");
        break;
    case 4:
        JOptionPane.showMessageDialog(null, "Deficiente");
        break;
    case 5:
        JOptionPane.showMessageDialog(null, "Suficiente");
        break;
    case 6:
        JOptionPane.showMessageDialog(null, "Bien");
        break;
    case 7: case 8:
        JOptionPane.showMessageDialog(null, "Notable");
        break;
    case 9: case 10:
        JOptionPane.showMessageDialog(null, "Sobresaliente");
        break;
    default:
        JOptionPane.showMessageDialog(null, "No es una nota valida");
        break;
}

    }
}