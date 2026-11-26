import javax.swing.JOptionPane;
public class Main {
    public static void main(String[] args) {

        int cant;
        int total=0;

        cant=Integer.parseInt(JOptionPane.showInputDialog(null,"Introduce la cantidad de personas:"));

        for(int contador=1;contador<cant+1;contador++){
           int edad;
            edad =Integer.parseInt(JOptionPane.showInputDialog(null,"Introduce la edad de la persona "+ contador));
            total+=edad;
        }
        total/=cant;
            JOptionPane.showMessageDialog(null,"La media de edad es "+total);
    }
}