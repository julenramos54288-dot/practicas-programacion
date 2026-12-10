import javax.swing.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayDeque;
import java.util.Queue;

public class Main {
    public static Queue<String> productos;
    public static Queue<LocalDate> fechas;
    public static Queue<String> productosNoCaducados;
    public static Queue<LocalDate> fechasNoCaducados;

    public static void main(String[] args) throws Exception {
        crearColas();
        try {
            datosProducto();
            eliminarProductosCaducados();
            JOptionPane.showMessageDialog(null,"Los productos no caducados son: "+productosNoCaducados);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage() + e.getClass(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void crearColas() throws Exception {
        productos = new ArrayDeque<>();
        fechas = new ArrayDeque<>();
        productosNoCaducados = new ArrayDeque<>();
        fechasNoCaducados = new ArrayDeque<>();
        
    }

    public static void datosProducto() throws Exception {
        do {
            validarNombreProducto();
            validarFecha();
        } while (JOptionPane.showConfirmDialog(null, "Desees seguir?", null, JOptionPane.YES_NO_OPTION) == 0);
    }

    public static void validarNombreProducto() {
        boolean error;
        do {
            error = false;
            try {
                productos.add(JOptionPane.showInputDialog(null, "Introduce el nombre del producto"));
            } catch (NullPointerException e) {
                JOptionPane.showMessageDialog(null, "No puedes dejar el campo vacio", "Error", JOptionPane.ERROR_MESSAGE);
                error = true;
            }

        } while (error);
    }

    public static void validarFecha() {
        boolean error;
        do {
            error = false;
            try {
                String ftexto;
                ftexto = JOptionPane.showInputDialog(null, "Introduce la fecha de caducidad en formato año-mes-dia");
                fechas.add(LocalDate.parse(ftexto));
            } catch (NullPointerException e) {
                JOptionPane.showMessageDialog(null, "Debes introducir un nombre", "Error", JOptionPane.ERROR_MESSAGE);
                error = true;
            } catch (DateTimeParseException e) {
                JOptionPane.showMessageDialog(null, "Debes introducir la fecha en formato año-mes-dia", "Error", JOptionPane.ERROR_MESSAGE);
                error = true;
            }
        } while (error);
    }
    
    public static void eliminarProductosCaducados(){
        while (!productos.isEmpty()) {
            if (fechas.peek().isBefore(LocalDate.now())) {
                productos.poll();
                fechas.poll();
            } else {
                productosNoCaducados.add(productos.poll());
                fechasNoCaducados.add(fechas.poll());
            }
        }
    }
}