import javax.swing.JOptionPane;
public class Main {
    public static void main(String[] args) {

    int cantAlumnos;
    int aprobados = 0;
    int nota = 0;
    int contador;
    cantAlumnos=Integer.parseInt(JOptionPane.showInputDialog( null,  "Introduce la cantidad de alunos por revisar."));

    for(contador = 1;contador<cantAlumnos+1;contador++)
    {
        nota = Integer.parseInt(JOptionPane.showInputDialog(null, "Introduce la nota del alumno " + contador));
        if (nota >= 6)
        {
            aprobados = aprobados + 1;
        }
    }
        JOptionPane.showMessageDialog(null, "Han aprobado "+aprobados+" alumnos.");
    }
    }
