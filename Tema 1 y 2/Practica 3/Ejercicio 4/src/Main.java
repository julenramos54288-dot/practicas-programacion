import javax.swing.*;
import java.time.LocalDate;
import java.time.Period;

public class Main {
    public static void main(String[] args) {
        JOptionPane.showMessageDialog(null, "Introduce las parametros de tu fecha de nacimiento");
        int ano=Integer.parseInt(JOptionPane.showInputDialog(null,"Introduce el año"));
        int mes=Integer.parseInt(JOptionPane.showInputDialog(null,"Introduce el mes"));
        int dia=Integer.parseInt(JOptionPane.showInputDialog(null,"Introduce el dia"));

        LocalDate fecha= LocalDate.of(ano,mes,dia);
        LocalDate hoy = LocalDate.now();

        JOptionPane.showMessageDialog(null,"Tienes "+Period.between(fecha,hoy).getYears()+" años");
    }
}