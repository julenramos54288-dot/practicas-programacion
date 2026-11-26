import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
       try {
            Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un numero");
            int n1 = sc.nextInt();
        System.out.println("Introduce otro numero");
            int n2 = sc.nextInt();
            int res =n1/n2;
            System.out.println("La division de esos numeros es "+res);
            System.out.println("La raiz cuadrada de el primer numero es "+ Math.sqrt(n1));
            System.out.println("La raiz cuadrada de el segundo numero es "+ Math.sqrt(n2));

        }catch(ArithmeticException e) {
        System.out.println("Error, no se puede hacer la operacion con ese numero");
        }catch (Exception e){
           System.out.println("El parametro introducido no es correcto");
       }
   }
}