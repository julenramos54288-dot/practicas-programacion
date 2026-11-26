import javax.swing.*;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        LocalDate f1=null;
        LocalDate f2 = null;
       f1= primerafecha(f1);
       f2= segundafecha(f2);
        JOptionPane.showMessageDialog(null, CompararFechas(f1, f2));

    }

    public static String CompararFechas(LocalDate f1, LocalDate f2) {
        if (f1.isBefore(f2))
            return "La primera fecha fue antes";
        else if (f1.isAfter(f2))
            return "La segunda fehca fue antes";
        else
            return "Son iguales";
    }

    public static LocalDate segundafecha(LocalDate f2) {
        JOptionPane.showMessageDialog(null,"Ahora vas a introducir los datos de la segunda fecha");
        int ano = Integer.parseInt(JOptionPane.showInputDialog(null, "Introduce el año"));
        int mes = Integer.parseInt(JOptionPane.showInputDialog(null, "Introduce el mes"));
        int dia = Integer.parseInt(JOptionPane.showInputDialog(null, "Introduce el dia"));
        f2 = LocalDate.of(ano, mes, dia);
        return f2;
    }

    public static LocalDate primerafecha(LocalDate f1) {
        JOptionPane.showMessageDialog(null,"Ahora vas a introducir los datos de la primera fecha");
        int ano = Integer.parseInt(JOptionPane.showInputDialog(null, "Introduce el año"));
        int mes = Integer.parseInt(JOptionPane.showInputDialog(null, "Introduce el mes"));
        int dia = Integer.parseInt(JOptionPane.showInputDialog(null, "Introduce el dia"));
        f1 = LocalDate.of(ano, mes, dia);
        return f1;
    }
}