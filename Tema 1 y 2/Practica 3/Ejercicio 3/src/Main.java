import javax.swing.*;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
      LocalDate fecha=null;
      fecha=pedirfecha(fecha);

    }
    public static LocalDate pedirfecha(LocalDate fecha){
        int ano=Integer.parseInt(JOptionPane.showInputDialog(null,"Introduce el año"));
        int mes=Integer.parseInt(JOptionPane.showInputDialog(null,"Introduce el mes"));
        int dia=Integer.parseInt(JOptionPane.showInputDialog(null,"Introduce el dia"))+10;
        fecha= LocalDate.of(ano,mes,dia);
        analizarfecha(fecha);
        return fecha;
    }

    public static LocalDate analizarfecha(LocalDate fecha){
            fecha= fecha.plusYears(3).plusDays(10).minusMonths(2);
            JOptionPane.showMessageDialog(null,"Era el " + ": " + fecha.getDayOfWeek() + ", " + fecha.getDayOfMonth() + " de " + fecha.getMonth() + " del año" + fecha.getYear());
        return fecha;
    }
}