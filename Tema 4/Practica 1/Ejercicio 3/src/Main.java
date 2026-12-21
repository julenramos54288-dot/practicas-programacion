import javax.swing.*;
import java.util.ArrayList;

public class Main {
    public static ArrayList<Persona> personas ;
    public static String nombreMax;
    public static void main(String[] args) {
        boolean error;
        int anoMax=99999;
        int mesMax=99999;
        int diaMax=99999;
        do {
            error = false;
            try {
                llenar();
                personaMayor(anoMax,mesMax,diaMax);
                viveElche();

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage() + " " + e.getClass(), "Error", JOptionPane.ERROR_MESSAGE);
                error = true;
            }
        } while (error);
    }
    public static void llenar(){
        Persona p1= new Persona("Juan","direccion","Elche",21,10,1999,01230);
        Persona p2 = new Persona("María", "direccion", "Valencia", 5, 3, 2017, 63352);
        Persona p3 = new Persona("Carlos", "direccion", "Alicante", 17, 8, 1988, 84501);
        Persona p4 = new Persona("Lucía", "direccion", "Madrid", 30, 12, 2001, 99856);
        Persona p5 = new Persona("Andrés", "direccion", "Sevilla", 9, 8, 1988, 14520);
        Persona p6 = new Persona("Helena", "direccion", "Barcelona", 22, 1, 1999, 36520);
        Persona p7 = new Persona("Pablo", "direccion", "Murcia", 14, 11, 2009, 02153);
        Persona p8 = new Persona("Imanol", "direccion", "Bilbao", 2, 4, 2003, 52103);
        Persona p9 = new Persona("Javier", "direccion", "Zaragoza", 28, 9, 1990, 98562);
        Persona p10 = new Persona("Pepe", "direccion", "Elche", 11, 7, 2008, 14751);
        personas=new ArrayList<>();
        personas.add(p1);
        personas.add(p2);
        personas.add(p3);
        personas.add(p4);
        personas.add(p5);
        personas.add(p6);
        personas.add(p7);
        personas.add(p8);
        personas.add(p9);
        personas.add(p10);
    }

    public static void personaMayor(int anoMax,int mesMax,int diaMax){
        ArrayList<Persona> temp = personas;
        for (int i = 0; i < personas.size(); i++){
            if (temp.getFirst().getaNacimiento()<=anoMax){
                if (temp.getFirst().getmNacimiento()<=mesMax){
                    if (temp.getFirst().getdNacimiento()<diaMax){
                        anoMax=temp.getFirst().getaNacimiento();
                        mesMax=temp.getFirst().getmNacimiento();
                        diaMax=temp.getFirst().getdNacimiento();
                        nombreMax=temp.getFirst().getNombre();
                    }
                }
            }
            temp.removeFirst();
        }
        JOptionPane.showMessageDialog(null, "La persona mas mayor del grupo es: "+nombreMax);
    }

    public static void viveElche(){
        ArrayList<Persona> temp = personas;
        StringBuilder nombres = new StringBuilder("Las personas que viven en elche son: ");
        for (int i = 0; i < personas.size(); i++){
            if (temp.getFirst().getCiudad().toLowerCase()=="elche"){
                nombres.append(temp.getFirst().getNombre()).append(" ,");
            }
            temp.removeFirst();
        }
    }
}