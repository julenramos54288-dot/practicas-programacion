import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        int num = (int) (Math.random() * 100) + 1;
        int intento = 0;
        int abajo = 0;
        int arriba = 100;
        String fin="";

        JOptionPane.showMessageDialog(null, "Numero escogido intenta adivinarlo!");

        while (true) {
            fin = JOptionPane.showInputDialog(null, "Introduce tu intento (Recuerda que el numero esta entre el " + abajo + " y el " + arriba +"    |Tambien puedes finalizar el juego escribiendo 'fin'|");

            if (fin.compareToIgnoreCase("fin")==0 ){
              JOptionPane.showMessageDialog(null, "El numero era el "+num);
              break;
          }

            intento=Integer.parseInt(fin);

            if (intento < num) {

                JOptionPane.showMessageDialog(null, "El numero es mas grande");
                if (intento > abajo) {
                    abajo = intento;
                }
            }
            else if (intento > num) {
                JOptionPane.showMessageDialog(null, "El numero es mas pequeño");

                if (intento < arriba) {
                    arriba = intento;
                }
            }
            else if (intento == num) {
                JOptionPane.showMessageDialog(null, "Felicidades as acertado!!! ");
                break;
            }

        }
    }
}
