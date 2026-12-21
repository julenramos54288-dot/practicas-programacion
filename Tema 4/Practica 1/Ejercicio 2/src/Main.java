import javax.swing.*;


public class Main {
    public static void main(String[] args) {
        Alumno[] alumnos = new Alumno[5];
        alumnos[0] = new Alumno(1, "Juan", "Vitoria", 644611716);
        alumnos[1] = new Alumno(2, "Pepe", "Bilbo", 778859937);
        alumnos[2] = new Alumno(3, "Luis", "Vitoria", 568192383);
        alumnos[3] = new Alumno(4, "Imanol", "Nanclares", 644611716);
        alumnos[4] = new Alumno(5, "Aitor", "Logroño", 611288812);
       boolean error ;
        do{
            error=false;
        try {
            int cod = Integer.parseInt(JOptionPane.showInputDialog(null, "Introduce el codigo del alumno"));
            boolean a = false;
            for (int i = 0; i < alumnos.length; i++) {
                if (alumnos[i].getCodigo() == cod) {
                    System.out.println(alumnos[i]);
                    a = true;
                }
            }
            if (!a) {
                System.out.println("No hay alumnos con ese codigo");
                error=true;

            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "El codigo esta compuesto por numeros unicamente", "ERROR", JOptionPane.ERROR_MESSAGE);
            error=true;
        }
    }while(error);
    }
}
