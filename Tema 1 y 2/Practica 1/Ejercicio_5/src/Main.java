import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        int radio;
        double resultado;
        Scanner sc= new Scanner(System.in);
        radio=sc.nextInt();
        resultado=  Math.PI * (double) radio * radio;
        System.out.println(resultado);
        sc.close();

    }
}