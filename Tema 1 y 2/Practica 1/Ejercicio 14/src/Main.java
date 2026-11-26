import javax.swing.JOptionPane;
public class Main {
    public static void main(String[] args) {
        int notaMayor=-1;
        int notaMenor=11;
        String nombreMayor="";
        String nombreMenor="";
        int cant=Integer.parseInt(JOptionPane.showInputDialog("Introduce la cantidad de alumnos"));
        for (int cont=1;cont<cant+1;cont++)
        {
            String nombre=JOptionPane.showInputDialog(null, "Introduce el nombre del alumno "+cont);
            int nota=Integer.parseInt(JOptionPane.showInputDialog(null, "Introduce la nota del alumno "));
            if(nota>notaMayor)
            {
                notaMayor=nota;
                nombreMayor=nombre;
            } else if (nota<notaMenor)
                {
                notaMenor=nota;
                nombreMenor=nombre;
                }
        }
            JOptionPane.showMessageDialog(null, "La nota mas alta es un "+notaMayor+" de "+nombreMayor);
            JOptionPane.showMessageDialog(null, "La nota mas baja es un "+notaMenor+" de "+nombreMenor);
    }
}