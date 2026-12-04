import javax.swing.*;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Main {
    public static Set<String> porteros;
    public static Set<String> delanteros;
    public static Set<String> centrocampistas;
    public static Set<String> defensas;

    public static void main(String[] args) {
        porteros = new HashSet<>(Arrays.asList("carlos", "marta", "miguel", "sofía", "pablo"));
        delanteros = new HashSet<>(Arrays.asList("laura", "javier", "lucía", "elena", "andrés"));
        centrocampistas = new HashSet<>(Arrays.asList("iker", "aitor", "unai", "maialen", "oihane"));
        defensas = new HashSet<>(Arrays.asList("john", "emma", "liam", "chloe", "josu"));
        boolean seguir = true;
        do {
            int opcion = menuSeleccion();
            switch (opcion) {
                case 1 -> bajasJugadores();
                case 2 -> altasJugadores();
                case 3 -> modificacionesJugadores();
                case 4 -> seguir = false;
            }
        } while (seguir);
    }

    public static int menuSeleccion() {
        int opcion = Integer.parseInt(JOptionPane.showInputDialog(null, """
                Escoje una de las opciones: 
                1- Dar de baja un jugador/juagdora
                2- Dar de alta un jugador/jugadora
                3- Modificar datos de de una posicion
                4- Salir"""));
        return opcion;
    }

    public static void bajasJugadores() {
        int pos = menuPosiciones();
        boolean seguir=true;
        do {
            if (pos == 1) {
                String borrar = JOptionPane.showInputDialog(null, "Escoge el jugador que desees borrar:\n" + porteros);
                porteros.remove(borrar.toLowerCase());
                if (!porteros.contains(borrar)){
                    seguir=false;
                    JOptionPane.showInputDialog(null,"El jugador no se ha encontrado, vuelve a intentarlo");
                }
            } else if (pos == 2) {
                String borrar = JOptionPane.showInputDialog(null, "Escoge el jugador que desees borrar:\n" + defensas);
                defensas.remove(borrar.toLowerCase());
                if (!defensas.contains(borrar)){
                    seguir=false;
                    JOptionPane.showInputDialog(null,"El jugador no se ha encontrado");
                }
            } else if (pos == 3) {
                String borrar = JOptionPane.showInputDialog(null, "Escoge el jugador que desees borrar:\n" + centrocampistas);
                centrocampistas.remove(borrar.toLowerCase());
                if (!centrocampistas.contains(borrar)){
                    seguir=false;
                    JOptionPane.showInputDialog(null,"El jugador no se ha encontrado, vuelve a intentarlo");
                }
            } else if (pos == 4) {
                String borrar = JOptionPane.showInputDialog(null, "Escoge el jugador que desees borrar:\n" + delanteros);
                delanteros.remove(borrar.toLowerCase());
                if (!delanteros.contains(borrar)){
                    seguir=false;
                    JOptionPane.showInputDialog(null,"El jugador no se ha encontrado, vuelve a intentarlo");
                }
            }
        }while(!seguir);
    }

    public static void altasJugadores() {
        int pos = menuPosiciones();
        boolean seguir=false;
        do {
            if (pos == 1) {
                String add =JOptionPane.showInputDialog(null, "Introduce el nombre del nuevo jugador/jugadora:").toLowerCase();
                porteros.add(add);
                if (porteros.contains(add)){
                    seguir=true;
                    JOptionPane.showInputDialog(null,"El jugador ya existe");
                }
            } else if (pos == 2) {
                String add =JOptionPane.showInputDialog(null, "Introduce el nombre del nuevo jugador/jugadora:").toLowerCase();
                defensas.add(add);
                if (defensas.contains(add)){
                    seguir=true;
                    JOptionPane.showInputDialog(null,"El jugador ya existe");
                }
            } else if (pos == 3) {
                String add =JOptionPane.showInputDialog(null, "Introduce el nombre del nuevo jugador/jugadora:").toLowerCase();
                centrocampistas.add(add);
                if (centrocampistas.contains(add)){
                    seguir=true;
                    JOptionPane.showInputDialog(null,"El jugador ya existe");
                }
            } else if (pos == 4) {
                String add =JOptionPane.showInputDialog(null, "Introduce el nombre del nuevo jugador/jugadora:").toLowerCase();
                delanteros.add(add);
                if (delanteros.contains(add)){
                    seguir=true;
                    JOptionPane.showInputDialog(null,"El jugador ya existe");
                }
            }
        }while(seguir);
    }

    public static void modificacionesJugadores() {
        int pos = menuPosiciones();
        if (pos == 1) {
           String mod= JOptionPane.showInputDialog(null,"Escoge el jugador que ddesees modificar\n "+porteros);
           porteros.remove(mod.toLowerCase());
           porteros.add(JOptionPane.showInputDialog(null,"Escribe el nombre por el que quieras cambiarlo"));
        } else if (pos == 2) {
            String mod= JOptionPane.showInputDialog(null,"Escoge el jugador que ddesees modificar\n "+defensas);
            defensas.remove(mod.toLowerCase());
            defensas.add(JOptionPane.showInputDialog(null,"Escribe el nombre por el que quieras cambiarlo"));
        } else if (pos == 3) {
            String mod= JOptionPane.showInputDialog(null,"Escoge el jugador que ddesees modificar\n "+centrocampistas);
            centrocampistas.remove(mod.toLowerCase());
            centrocampistas.add(JOptionPane.showInputDialog(null,"Escribe el nombre por el que quieras cambiarlo"));
        } else if (pos == 4) {
            String mod= JOptionPane.showInputDialog(null,"Escoge el jugador que ddesees modificar\n "+delanteros);
            delanteros.remove(mod.toLowerCase());
            delanteros.add(JOptionPane.showInputDialog(null,"Escribe el nombre por el que quieras cambiarlo"));

        }
    }

    public static int menuPosiciones() {
        int pos = Integer.parseInt(JOptionPane.showInputDialog(null, """
                Escoje la posicion de el jugador/jugadora
                1- Portero/a
                2- Defensa
                3- Centro campista
                4- Delantero/a"""));
        return pos;
    }

}