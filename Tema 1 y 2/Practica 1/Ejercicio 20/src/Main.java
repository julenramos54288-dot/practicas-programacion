import javax.swing.JOptionPane;
public class Main {
    private static int num =0;
    public static void main(String[] args) {
        num=Integer.parseInt( JOptionPane.showInputDialog(null,"Introduce el numero deseado:"));
        String todos = "";
        todos=buscarNumerosPrimos(todos);
        JOptionPane.showMessageDialog(null,todos);

    }
    public static String buscarNumerosPrimos( String todos){
        int cont;
        todos="";
        for (int i=2;i<=num;i++){
            cont=0;
            for (int b=1;b<=i;b++){
                if(i%b==0)
                        cont+=1;
            }
            if (cont==2) {
                todos = todos + "  " + String.valueOf(i);
            }
        }
        return todos;
    }
}