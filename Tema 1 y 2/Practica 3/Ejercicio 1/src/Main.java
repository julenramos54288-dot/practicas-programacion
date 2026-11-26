import javax.swing.JOptionPane;
import java.time.LocalDate;
import  java.time.format.DateTimeFormatter;


public class Main {
    public static void main(String[] args) {
    int ano=Integer.parseInt(JOptionPane.showInputDialog(null,"Introduce el año"));
    int mes=Integer.parseInt(JOptionPane.showInputDialog(null,"Introduce el mes"));
    int dia=Integer.parseInt(JOptionPane.showInputDialog(null,"Introduce el dia"));

        LocalDate fecha= LocalDate.of(ano,mes,dia);

        String f1= fecha.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        String f2= fecha.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        String f3= fecha.format(DateTimeFormatter.ofPattern("MM dd,yyyy"));
        JOptionPane.showMessageDialog(null,"los tres formatos para es fecha son: " +f1+" | "+f2+" | "+f3);


    }
}