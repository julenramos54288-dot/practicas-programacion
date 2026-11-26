import javax.swing.JOptionPane;
public class Main {
    private static int num=0;
    public static void main(String[] args) {
        
        String prm="";
        int cont=0;
        num = Integer.parseInt(JOptionPane.showInputDialog(null, "Introduce el numero deseado"));
        prm=definirNumeroPrimo(cont, prm);
        JOptionPane.showMessageDialog(null,prm);
    }
    private static String definirNumeroPrimo(int cont,String prm) {

        for( int i=1;i<=num;i++){
            if (num%i==0)
                cont+=1;
        }
        if (cont<=2)
            prm="El numero es primo";
        else
            prm="El numero no es primo";

        return prm;
    }
}