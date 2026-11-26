import javax.swing.JOptionPane;
public class Main {
    public static void main(String[] args) {
        int pos;
        int n1=1;
        int n2=1;
        int n3=0;
        int i=3;
        pos=Integer.parseInt(JOptionPane.showInputDialog(null, "Introduce la posicion deseada:"));
        if(pos<=3)
        {
            if(pos==1)
                n3=0;
            else
                n3=1;
        }
        else
        {
            for (i = 4;i<=pos;i++)
            {
            n3=n1+n2;
            n1=n2;
            n2=n3;
            }
        }
        JOptionPane.showMessageDialog(null,"el numero en esa posicion es "+n3);
    }
}