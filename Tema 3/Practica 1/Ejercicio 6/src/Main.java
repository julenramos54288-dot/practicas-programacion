import javax.swing.*;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] productos = {10, 23, 30, 47, 55, 65, 135, 256, 526, 663};
        int[] cantVendida = new int[10];
        boolean finalizar = false;
        StringBuilder ticket = new StringBuilder("");
        do {
            int producto = Integer.parseInt(JOptionPane.showInputDialog(null, "Introduce el codigo de el producto:"));
            if (Arrays.binarySearch(productos, producto) >= 0) {
                int cantidad = Integer.parseInt(JOptionPane.showInputDialog(null, "Introduce la cantidad del producto vendida"));
                int pos = Arrays.binarySearch(productos, producto);
                cantVendida[pos] = cantidad + cantVendida[pos];
                int i = JOptionPane.showConfirmDialog(null, "Deseas registrar mas ventas?", null, JOptionPane.YES_NO_OPTION);
                if (i == 1) {
                    finalizar = true;
                }
            } else {
                JOptionPane.showMessageDialog(null, "Introduce un codigo de producto valido");
            }

        } while (!finalizar);
        for (int i = 0; i < productos.length - 1; i++) {
            for (int j = i + 1; j < productos.length; j++) {
                if (cantVendida[j] > cantVendida[j + 1]) {
                    int temp = cantVendida[j + 1];
                    int temp2 = productos[j + 1];
                    cantVendida[j + 1] = cantVendida[j];
                    productos[j + 1] = productos[j];
                    cantVendida[j] = temp;
                    productos[j] = temp2;
                }
            }
        }
        for (int i = 0; i < productos.length; i++) {
            ticket.append("Producto " + productos[i] + ": " + cantVendida[i] + " unidades vendidas\n");
        }
        JOptionPane.showMessageDialog(null, ticket);
    }
}