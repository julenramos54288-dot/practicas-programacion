import javax.swing.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class Main {
    public static String frase = "";
    public static void main(String[] args) {
try {
    int a = 0;
    while (a != 5) {
        a = Integer.parseInt(JOptionPane.showInputDialog("Escoje una de la opciones:\n" +
                "1:Solicitar una cadena de caracteres\n" +
                "2:Visualizar el caracter de la posición x de una cadena de caracteres\n" +
                "3:Convertir una cadena de caracteres en un numero entero\n" +
                "4:Convertir una cadena de caracteres en una fecha.\n" +
                "5:Finalizar"));
        switch (a) {
            case 1:
                SolicitarCadena();
                a = 0;
                break;
            case 2:
                VisualizarCaracter();
                a = 0;
                break;
            case 3:
                Convertir();
                a = 0;
                break;
            case 4:
                Fecha();
                a = 0;
                break;
        }
    }
    }catch (StringIndexOutOfBoundsException e) {
                JOptionPane.showMessageDialog(null,"Introduce primero una cadena de caracteres o introduce una posicion valida");
             }catch (NumberFormatException e){
    JOptionPane.showMessageDialog(null,"Introduce una cadena compuesta por numeros");
}catch (DateTimeParseException e){
    JOptionPane.showMessageDialog(null,"Introduce bien el formato de la fecha");
}catch (Exception e) {
    JOptionPane.showMessageDialog(null, "Error "+e.getClass()+" "+e.getMessage());
}
    }
    public static void SolicitarCadena() {
        frase = JOptionPane.showInputDialog("Introduce una cadena de caracteres");

    }

    public static void VisualizarCaracter() {
        int x = Integer.parseInt(JOptionPane.showInputDialog("Introduce la posicion deseada:"));
        JOptionPane.showMessageDialog(null, "El caracter es " + frase.charAt(x));
    }

    public static void Convertir() {
        int x = Integer.parseInt(frase);
        JOptionPane.showMessageDialog(null, x);
    }

    public static void Fecha() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate fecha = LocalDate.parse(frase, formato);
        JOptionPane.showMessageDialog(null, fecha);
    }
}