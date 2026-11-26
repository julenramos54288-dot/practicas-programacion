import javax.swing.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Main {
    public static int unidadesMayor=0;
    public static LocalDate fechaMayor= LocalDate.of (9999,01,01);

    public static void main(String[] args) throws Exception {
        //definir todas las variables
        int unidades;
        boolean i = true, error=false;
        String nombre, caducidadTexto= "" ,NombreMayor="", NombreUnidadesMayor="", NombreFechaMayor="";
       do{
        try {
           do {
               //Introducir los datos de todos los productos
               nombre = JOptionPane.showInputDialog(null, "Introduce el nombre del producto");
               unidades = Integer.parseInt(JOptionPane.showInputDialog(null, "Introduce las unidades existentes"));
               caducidadTexto = JOptionPane.showInputDialog(null, "Introducce la fecha de caducidad del producto   dia/mes/año");
               DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
               LocalDate caducidadFecha = LocalDate.parse(caducidadTexto, formato);

               //comprobar si el nombre actual es mas largo que el antiguo
               NombreMayor = ComprobarNombres(nombre, NombreMayor);

               //comprobar si el nuevo producto tine mas unidades que el ultimo que mas tenia
               NombreUnidadesMayor = ComprobarCantidad(unidades,nombre, NombreUnidadesMayor);

               //Comprobar que fecha de caducidad esta mas cerca
               NombreFechaMayor = ComprobarFechaDeCaducidad(caducidadFecha, NombreFechaMayor, nombre);

               //comprobar si el usuario necesita seguir ejecutando el programa
               int a = JOptionPane.showConfirmDialog(null, "Deseas seguir?");
               if (a == 0) {
                   i = true;
               } else {
                   i = false;
               }
               error=false;
           } while (i);
           //localizamos los errores
            } catch (Exception e)
                {
                    JOptionPane.showMessageDialog(null, "Error " + e.getMessage() + " " + e.getClass());
                    error=true;
                }
       }while(error);
            JOptionPane.showMessageDialog(null, "El producto con el nombre mas largo es " + NombreMayor + "\n" +
                    "El producto del que mas cantidad hay es " + NombreUnidadesMayor + " con " + unidadesMayor + " unidades\n" +
                    "El producto que tiene la fecha de consumicion mas proxima es " + NombreFechaMayor + " que es el " + fechaMayor);

    }
    public static String ComprobarNombres(String nombre,String NombreMayor) throws Exception{
            if (nombre.length()>NombreMayor.length())
                NombreMayor=nombre;
        return NombreMayor;
    }
    public static String ComprobarCantidad(int unidades,String nombre,String NombreunidadesMayor) throws  Exception{
        if (unidades>unidadesMayor)
        {
            unidadesMayor=unidades;
            NombreunidadesMayor=nombre;
        }
        return NombreunidadesMayor;
    }
    public static String ComprobarFechaDeCaducidad (LocalDate caducidadFecha, String NombreFechaMayor,String nombre){
        if (caducidadFecha.isBefore(fechaMayor)) {
            fechaMayor=caducidadFecha;
            NombreFechaMayor=nombre;
        }
        return NombreFechaMayor;
    }
}