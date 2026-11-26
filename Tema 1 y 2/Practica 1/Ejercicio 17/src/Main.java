import javax.swing.JOptionPane;
public class Main {
    public static void main(String[] args) {
     int base;
     int exp;
     int res=1;

     base=Integer.parseInt(JOptionPane.showInputDialog(null,"Introduce la base:"));
     exp=Integer.parseInt(JOptionPane.showInputDialog(null,"Introduce el exponente:"));
    for(int i=0;i<exp;i++)
    {
    res*=base;
    }
    JOptionPane.showMessageDialog(null,"El resultado es "+res);
    }
}