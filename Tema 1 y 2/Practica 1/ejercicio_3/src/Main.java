import java.util.Scanner;
public class Main {
    public static void main(String[] args ) {
        int numero1;
        int numero2;
        long resultado;

        Scanner sc = new Scanner(System.in);
        numero1 = sc.nextInt();
        numero2 = sc.nextInt();
        resultado = (long) numero1 * numero2;
        System.out.println(resultado);
        sc.close();
        }
    }
