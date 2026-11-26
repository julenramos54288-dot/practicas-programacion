import javax.swing.JOptionPane;
public class Main {
    public static void main(String[] args) {
int n1;
int n2;
int n3;
n1=Integer.parseInt(JOptionPane.showInputDialog("Introduce el primer numero:"));
n2=Integer.parseInt(JOptionPane.showInputDialog("Introduce el segundo numero"));
n3=Integer.parseInt(JOptionPane.showInputDialog("Introduce el tercer numero"));
if (n1>n2 && n1>n3){
    JOptionPane.showMessageDialog(null, n1+" Es el numero mas grande");
} else if (n2>n3) {
    JOptionPane.showMessageDialog(null, n2+" Es el numero mas grande");
}else{
    JOptionPane.showMessageDialog(null, n3+" Es el numero mas grande");
}

if (n1<n2 && n1<n3){
    JOptionPane.showMessageDialog(null, n1+" Es el numero mas pequeño");
} else if (n2<n3) {
    JOptionPane.showMessageDialog(null, n2+" Es el numero mas pequeño");
}else{
    JOptionPane.showMessageDialog(null, n3+" Es el numero mas pequeño");
        }

    }
}