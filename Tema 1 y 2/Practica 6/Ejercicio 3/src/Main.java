import javax.swing.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class Main {
    public static void main(String[] args) throws Exception {
        int opcion=0;
        boolean error;
        do {
            error=false;
            try {
                //seleccionar una de las opciones del menu
                opcion=seleccionDelMenu(opcion);
                //switch tras la sellecion en el menu para decidir que parte del programa ejecutar
                switch (opcion){
                    case 1: calcularEdad();
                         break;
                    case 2:numerosParesYPrimos();
                         break;
                    case 3:examinarPalindromo();
                        break;
                    case 4:break;
                }
                //comprobamos todos los errores posibles
            } catch(DateTimeParseException e){
                JOptionPane.showMessageDialog(null,"Introduce una fecha valida en el formato año-mes-dia");
                error=true;
            }
            catch(NumberFormatException e){
                //en caso de ser 0 significa que no se ha introducido ningun numero ni letra en el menu, es decir, han intentado cancelar o cerrar forzadamente el programa
                if(opcion==0)
                    JOptionPane.showMessageDialog(null,"Introduce un  numero entre el 1 y el 4\n Si deseas finalizar el programa escoje la opcion 4 en el menu.");
               else
                   /*
                   si no es 0 y da error significa que han introducido una letra o caracter.
                   La valicadacion de que se halla escojido un numero del menu se encuentra en la misma funcion
                    */
                   JOptionPane.showMessageDialog(null,"Introduce un numero");
                error=true;
            }catch (NullPointerException e){
                JOptionPane.showMessageDialog(null,"Si deseas finalizar el programa escoje la opcion 4 en el menu.");
                error=true;
            }catch (Exception e) {
                //salta este mensaje unicamente si ocurre un error totalmente inesperado
                JOptionPane.showMessageDialog(null, "Error "+e.getMessage()+" " +e.getClass());
                error=true;
            }
        }while (error);
    }

    public static int seleccionDelMenu(int opcion) throws  Exception {
       do{
        opcion = Integer.parseInt(JOptionPane.showInputDialog(null, "Escoje una de las opciones:\n" +
                "1.- Calcular la edad de una persona\n" +
                "2.- Numeros pares y primos\n" +
                "3.- Palindromo\n" +
                "4.- Salir"));
        //aqui hacemos la validacion de que si se halla introducido un numero de los posibles en el menu
    }while(opcion<1||opcion>4);
     return opcion;
    }

    public static void calcularEdad() throws Exception{
        String fechaTexto;
        LocalDate fechaNacimiento;
        do {
            fechaTexto = JOptionPane.showInputDialog(null, "Introduce la fecha de nacimiento en formato año-mes-dia");
            fechaNacimiento = LocalDate.parse(fechaTexto);
            //comprobamos que la fecha introducida no sea mas tarde que la fecha actual ya que seria imposible
        }while(LocalDate.now().isBefore(fechaNacimiento));
        //con la fecha actual y la fecha del sistema sacamos la diferencia de años que es la edad de la persona nacida en esa fecha
        JOptionPane.showMessageDialog(null ,"Tiene "+LocalDate.now().compareTo(fechaNacimiento)+" años");

    }

    public static void numerosParesYPrimos() throws Exception{
        int n1,n2;
        StringBuilder cadena= new StringBuilder();
        boolean a;
        do {
            a=false;
            n1 = Integer.parseInt(JOptionPane.showInputDialog("Introduce el primer numero:"));
            n2 = Integer.parseInt(JOptionPane.showInputDialog("Introduce el segundo numero:"));
            //validamos los numeros
            a=validarNumeros(n1,n2,a);
        }while(a);
        for (int i = n1; i <= n2; i++)
        {
            boolean par = false;
            //numero par?
                if (i % 2 == 0)
                {
                    par = true;
                    cadena.append(i).append(" PAR \n");
                }
             //si no es par comprobamos si es primo
              if (!par){
                  cadena.append(i).append(" IMPAR ");
                 int cont=0;
                 for (int j=1;j<=i;j++)
                 {
                     //dividimos entre todos los numeros desde el 1 al i
                     if(i%j==0)
                         cont+=1;
                 }
                 //si unicamente a tenido 2 divisores es primos
                     if (cont==2) {
                         cadena.append(" PRIMO \n");
                    } else
                         cadena.append("\n");
              }

        }
        JOptionPane.showMessageDialog(null, cadena);
            }

    public static boolean validarNumeros(int n1, int n2, boolean a){
      //si el primer numero es mayor que el segundo, volvemos a pedir que introduzca ambos parametros
        if (n1>n2||n1==n2) {
            a=true;
            JOptionPane.showMessageDialog(null,"El primer numero debe de ser mas pequeño que el segundo");
        }
            return a;
    }

    public static void examinarPalindromo() throws Exception{
        StringBuilder palabra;
        String palabraInvertida;
        do {
             palabra =  new StringBuilder(JOptionPane.showInputDialog(null, "Introduce la palabara que desees analizar:"));
            palabraInvertida = new StringBuilder(palabra).reverse().toString();
            //si no se ha introducido nada, un espacio o la palabra contiene numeros o caracteres se vuelve a pedir
        }while (palabraInvertida.isBlank()||!palabraInvertida.matches("[a-zA-Z]+"));
        //comprobamos si la palabra invertida coincide con la palabra normal, si coincide es un palindromo
        if(palabraInvertida.compareToIgnoreCase(palabra.toString())==0) {
            JOptionPane.showMessageDialog(null,"La palabra "+palabra+" es un palindromo");
        }else {
            JOptionPane.showMessageDialog(null,"La palabra "+palabra+" no es un palindromo");
        }
    }
}