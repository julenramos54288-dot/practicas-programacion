import javax.swing.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class Main {
    public static double precio;
    public static int cantidad;
    public static int iva;
    public static double iva4=0;
    public static double iva10=0;
    public static double iva21=0;
    public static double totalSinIva = 0;
    public static void main(String[] args) {
        LocalDate fecha ;
        StringBuilder detalles= new StringBuilder("LINEAS DE DETALLE:\n");
        boolean error;
       do {
           error=false;
           try {
              String nombre = JOptionPane.showInputDialog(null, "Introduce tu nombre o fin si deseas finalizar:");
              if (!nombre.equalsIgnoreCase("fin")) {
                  fecha = fechaPedido();
                  detalles = pedirDatosDeProductos(detalles);
                  StringBuilder tiquet = new StringBuilder("NOMBRE: " + nombre + " FECHA DEL PEDIDO: " + fecha + "\n");
                  tiquet = crearTiquetCompleto(tiquet, detalles);
                  JOptionPane.showMessageDialog(null, tiquet);
               }
           } catch (DateTimeParseException e){
               JOptionPane.showMessageDialog(null, "Error, el formato de la fecha no es correcto");
               error=true;
           } catch (NullPointerException e){
               JOptionPane.showMessageDialog(null,"Programa finalizado");
           }catch (NumberFormatException e){
               JOptionPane.showMessageDialog(null,"Parametro no valido debes introducir un numero ");
               error=true;
           }
           catch (Exception e) {
               JOptionPane.showMessageDialog(null, "Error " + e.getClass() + " " + e.getMessage());
               error=true;
           }

       }while (error);
    }

    public static LocalDate fechaPedido()throws Exception{
        String fechaTexto=JOptionPane.showInputDialog(null,"Introduce la fecha en formato dia/mes/año:");
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        return   LocalDate.parse(fechaTexto,formato);
    }

    public static StringBuilder pedirDatosDeProductos(StringBuilder detalles) throws Exception{
       boolean i=true;
       int a;
       do {
            //pedir todos los datos de los productos
            cantidad = Integer.parseInt(JOptionPane.showInputDialog(null, "Introduce la cantidad del producto:"));
            precio = Double.parseDouble(JOptionPane.showInputDialog(null, "Introduce el precio unitario del producto:"));
            do {
                iva = Integer.parseInt(JOptionPane.showInputDialog(null, "Introduce el porcentaje de iva"));
            } while (iva != 21 && iva != 10 && iva != 4);
            detalles.append(cantidad).append("x").append(precio).append("=").append(cantidad * precio).append("\n");
            //hacer todos los calculos necesarios del iva
            datosDeIva();
            //confirmar si quedan mas productos en la compra
            a=JOptionPane.showConfirmDialog(null, "¿Deseas seguir?");
            totalSinIva = totalSinIva+(precio*cantidad);
        }while (a==0);
        detalles.append("TOTAL SIN IVA: ").append(totalSinIva).append("\n");
        return detalles;
    }

    public static void datosDeIva() throws Exception{
        if (iva==4){
            iva4=iva4+(precio*cantidad);
            } else if (iva==10) {
            iva10=iva10+(precio*cantidad);
        }else{
            iva21=iva21+(precio*cantidad);
        }
    }

    public static StringBuilder crearTiquetCompleto(StringBuilder tiquet, StringBuilder detalles) throws Exception{
        //Poner todos los detalles de los productos
        tiquet.append(detalles);
        //poner todos los detalles del iva
        if(iva4!=0){
           iva4= Math.round(iva4 * 100.0) / 100.0;
            tiquet.append("4% de ").append(iva4).append(" = ").append(iva4 * 0.04).append("\n");
        } else if (iva10!=0) {
            iva10= Math.round(iva10 * 100.0) / 100.0;
            tiquet.append("10% de ").append(iva10).append(" = ").append(iva10 * 0.1).append("\n");
        } else if (iva21!=0){
            iva21= Math.round(iva21 * 100.0) / 100.0;
            tiquet.append("21% de ").append(iva21).append(" = ").append(iva21 * 0.21).append("\n");
        }
        double totalIva= (iva4*0.04)+(iva10*0.1)+(iva21*0.21);
        totalIva = Math.round(totalIva * 100.0) / 100.0;
        tiquet.append("TOTAL IVA: ").append(totalIva).append("\n");
        double precioFinal=(totalIva+totalSinIva);
        precioFinal = Math.round(precioFinal * 100.0) / 100.0;
        tiquet.append("TOTAL CON IVA: ").append(precioFinal);
        return tiquet;
    }
}