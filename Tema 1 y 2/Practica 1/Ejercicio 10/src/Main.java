import javax.swing.JOptionPane;
public class Main {
    public static void main(String[] args) {
long min;
double pago;

min=Long.parseLong(JOptionPane.showInputDialog("Introduce los minutos consumidos:"));
if(min<=300){
    pago=min*0.04;
    JOptionPane.showMessageDialog(null, "Debes pagar: "+pago +"€" );
} else if (min<=500) {
    pago=min*0.03;
    JOptionPane.showMessageDialog(null, "Debes pagar: "+pago+"€");
} else if (min<800) {
    pago=((min-300)*0.02)+300*0.03;
    JOptionPane.showMessageDialog(null, "Debes pagar: "+pago+"€");
} else if (min>800) {
    pago=(((min-300)*0.02)+300*0.03)*0.9875;
    JOptionPane.showMessageDialog(null, "Debes pagar: "+pago+"€");
}
    }
}