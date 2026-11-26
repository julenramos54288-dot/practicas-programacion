import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int base;
        int altura;
        long resultado;

        Scanner sc = new Scanner(System.in);
        base = sc.nextInt();
        altura = sc.nextInt();
        resultado = base * 2L + altura * 2L;
        System.out.println(resultado);
        sc.close();

    }
}