import javax.swing.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.regex.Pattern;

public class Main {
    static boolean error = false;
    public static void main(String[] args) {
        do {
            error=false;
            try {
                int opcion = 0;
                opcion = menu(opcion);
                switch(opcion){
                    case 1 -> datosCliente();
                    case 2 -> datosAlquiler();
                    case 3 -> JOptionPane.showMessageDialog(null,"==PROGRAMA FINALIZADO==");
                }
            } catch (Exception e) {
                System.out.println(e.getMessage() + " " + e.getClass());
                error = true;
            }
        } while (error);
    }

    public static int menu(int opcion) {
       do {
           error=false;
           try {
               opcion = Integer.parseInt(JOptionPane.showInputDialog(null, "==ESCOGE UNA OPCION==\n" +
                       "1.- Registrar alquiler\n" +
                       "2.- Ver resumen del dia \n" +
                       "3.- Salir"));
           } catch (Exception e) {
               System.out.println(e.getMessage() + " " + e.getClass());
               error = true;
           }
       }while(error);
       return opcion;
    }

    public static void datosCliente (){
        do{
            try {
                String nombre;
                do {
                    nombre = JOptionPane.showInputDialog(null, "Introduce tu nombre");
                } while(!nombre.matches("[a-zA-Z]{3}"));
                boolean fechaInvalida=false;
                do {
                    LocalDate fechaNacimiento;
                    fechaInvalida=false;
                    DateTimeFormatter formato =DateTimeFormatter.ofPattern("dd/MM/yyy");
                    String fechaTexto=JOptionPane.showInputDialog(null,"Introduce tu fecha de nacimineto: (dd/MM/yyyy)");
                    if(!fechaTexto.matches("[0-9]{2}/[0-9]{2}/[0-9]{4}")){
                        JOptionPane.showMessageDialog(null,"La fecha debe de estar en formato dia/mes/año");
                        fechaInvalida=true;
                    } else if (fechaTexto == null || fechaTexto.isEmpty() || fechaTexto.isBlank()) {
                        JOptionPane.showMessageDialog(null,"Debes introducir tu fecha de nacimiento");
                        fechaInvalida=true;
                    }else if (LocalDate.parse(fechaTexto, formato)) {
                    JOptionPane.showMessageDialog(null,"Debes introducir tu fecha de nacimiento");
                    fechaInvalida=true;
                }else if (fechaTexto == null || fechaTexto.isEmpty() || fechaTexto.isBlank()) {
                    JOptionPane.showMessageDialog(null,"Debes introducir tu fecha de nacimiento");
                }
                }while(fechaInvalida);

            }catch (Exception e) {
                System.out.println(e.getMessage() + " " + e.getClass());
                error = true;
            }
        }while(error);

    }
}