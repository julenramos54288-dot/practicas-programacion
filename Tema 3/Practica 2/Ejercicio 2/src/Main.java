import javax.swing.*;
import java.util.ArrayList;

public class Main {
    public static String[] asignaturasValidas;
    public static ArrayList<String> nombresAlumnos;
    public static ArrayList<ArrayList<String>> asignaturasAlumnos;
    public static ArrayList<ArrayList<Double>> notasAlumnos;
    //todo sin terminar falta la media
    public static void main(String[] args) {
        asignaturasValidas = new String[]{"PROG", "LM", "ED", "BD", "ING", "IPE", "DIGI", "SOS"};
        nombresAlumnos = new ArrayList<>();
        asignaturasAlumnos = new ArrayList<>();
        notasAlumnos = new ArrayList<>();
        pedirDatosAlumnos();
        for (int i = 0; i < nombresAlumnos.size(); i++) {
            System.out.println(nombresAlumnos.get(i));
            for (int j = 0; j < asignaturasAlumnos.get(i).size(); j++) {
                System.out.println(asignaturasAlumnos.get(i).get(j)+" "+notasAlumnos.get(i).get(j));
            }
        }
    }

    public static void pedirDatosAlumnos() {
        int numeroAlumno = 0;
        do {
            nombresAlumnos.add(JOptionPane.showInputDialog(null, "Introduce el nombre del alumno"));
            asignaturasAlumnos.add(new ArrayList<>());
            pedirAsignaturasAlumnos(numeroAlumno);
            ;

            numeroAlumno++;
        } while (JOptionPane.showConfirmDialog(null, "Hay mas alumnos?", null, JOptionPane.YES_NO_OPTION) == 0);
    }

    public static void pedirAsignaturasAlumnos(int numeroAlumno) {
        String asignatura;
        boolean valido = false;
        int numeroAsignatura = 0;
        do {
            do {
                asignatura = JOptionPane.showInputDialog(null, "Introduce una de las asignaturas del alumno");
                for (int i = 0; i < asignaturasValidas.length - 1; i++) {
                    if (asignatura.toUpperCase().equals(asignaturasValidas[i])) {
                        asignaturasAlumnos.get(numeroAlumno).add(asignatura);
                        valido = true;
                    }
                }
            } while (!valido);
            notasAlumnos.add(new ArrayList<>());
            pedirNotasAlumnos(numeroAsignatura);
            numeroAsignatura++;
        } while (JOptionPane.showConfirmDialog(null, "Hay mas asignaturas?", null, JOptionPane.YES_NO_OPTION) == 0);
    }

    public static void pedirNotasAlumnos(int numeroAsignatura) {
        double nota = -1;
        boolean valido = false;
        do {
            nota = Double.parseDouble(JOptionPane.showInputDialog(null, "Introduce la nota del alumno en la asignatura"));
            if (nota > 0 || nota < 10) {
                notasAlumnos.get(numeroAsignatura).add(nota);
                valido=true;
            }
        } while (!valido);

    }
}