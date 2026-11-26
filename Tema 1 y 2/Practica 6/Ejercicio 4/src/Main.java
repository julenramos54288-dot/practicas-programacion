import javax.swing.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Main {
    public static StringBuilder ticket=new StringBuilder();
    public static int saldoFinal=0;
    public static String nombre;
    public static int numCuenta;
    public static int saldoInicial;
    public static void main(String[] args) {
        boolean error;
        int a=1;
do {
    error=false;
    try {
        do {
            pedirDatos();
            movimientosDeCuenta();
            a=masClientes();
            ticket.append("\n Saldo actualizado de la cuenta ").append(numCuenta).append(" del cliente ").append(nombre).append(" el dia ").append(LocalDate.now()).append(" es de ").append(saldoFinal).append("\n");
        }while(a==0);
        JOptionPane.showMessageDialog(null,ticket);
    }catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(null, "Debes introducir un número válido.");
        error=true;
    }catch (NullPointerException e) {
        JOptionPane.showMessageDialog(null, "Operación cancelada por el usuario.");
    }catch (java.time.format.DateTimeParseException e) {
        JOptionPane.showMessageDialog(null, "La fecha debe tener el formato dia-mes-año.");
        error=true;
    }catch (Exception e){
        System.out.println("Error "+e.getClass()+" "+e.getMessage());
        error=true;
    }
}while(error);
    }
    public static void pedirDatos() throws Exception{
        do {
            nombre = JOptionPane.showInputDialog("Introduce el nombre de el titular de la cuenta:");
            if (!nombre.matches("[a-zA-Z]+"))
                JOptionPane.showMessageDialog(null,"Unicamente debes introducir letras");
        }while(!nombre.matches("[a-zA-Z]+"));
        numCuenta=Integer.parseInt(JOptionPane.showInputDialog("Introduce el numero de cuenta:"));
        saldoInicial=Integer.parseInt(JOptionPane.showInputDialog("Introduce el saldo inicial de la cuenta"));
        saldoFinal=saldoInicial;
        ticket.append("Cliente: ").append(nombre).append("\n").append("Cuenta: ").append(numCuenta).append("\n").append("Saldo inicial: ").append(saldoInicial).append("\n");
    }
    public static void movimientosDeCuenta()throws Exception{
        int importe;
        do{
            importe=Integer.parseInt(JOptionPane.showInputDialog("Introduce el importe del movimiento:"));
            ticket.append("-").append(importe);
            if(importe!=0){
                tipoDeMovimiento(importe);
                fechaMovimiento();
            }
        }while(importe!=0);
    }
    public static void tipoDeMovimiento(int importe) throws Exception{
        String movimiento;
        do {
            movimiento = JOptionPane.showInputDialog("Reintegro o Imposicion");
            movimiento.toLowerCase().trim();
        }while(!movimiento.equals("reintegro") && !movimiento.equals("imposicion"));
        if (movimiento.equals("reintegro"))
            saldoFinal-=importe;
        else
            saldoFinal+=importe;
        ticket.append(" ").append(movimiento);
    }
    public static void fechaMovimiento () throws Exception{

        String fechaTexto=JOptionPane.showInputDialog("Introduce la fecha en formato dia-mes-año");
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        LocalDate fecha= LocalDate.parse(fechaTexto,formato);
        ticket.append(" ").append(fecha).append("\n");
    }
    public static int masClientes() throws Exception{
        int a = JOptionPane.showConfirmDialog(null, "Hay mas clientes o cuentas?");
        return a;
    }
}