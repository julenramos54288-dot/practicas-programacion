import javax.swing.JOptionPane;
public class Main {
    public static void main(String[] args) {
        int alumnos = 1;
        int peso = 0;
        int sexo = 0;
        int altura = 0;
        int ChicosAdmitidos = 0;
        int ChicasAdmitidas = 0;
        while (alumnos < 5) {
            JOptionPane.showMessageDialog(null, "A continuacion deberas introducir el peso, edad, nombre, sexo y estatura del alumno " + alumnos);
            JOptionPane.showInputDialog("Nombre");
            peso = Integer.parseInt(JOptionPane.showInputDialog("Peso (en kilogramos)"));
            Integer.parseInt(JOptionPane.showInputDialog("Edad"));
            sexo = Integer.parseInt(JOptionPane.showInputDialog("sexo   1 =>masculino  2 =>femenino"));
            altura = Integer.parseInt(JOptionPane.showInputDialog("altura (en centimetros)"));

            if (sexo == 1) {
                //El sexo es masculino
                if (altura >= 170 && peso >= 70)
                {
                    //Si cumple ambos requisitos es admitido
                    ChicosAdmitidos += 1;
                }
            } else {
                //Si no es masculino es femenino
                if (altura >= 160 && peso >= 60) {
                    ChicasAdmitidas += 1;
                }
            }
//cada vez que se recogen y procesan todos los datos se suma uno al contador de alumnos analizados
                alumnos = alumnos + 1;

        }
//Tras analizar todos los alumnos se muestra la cantidad de cada genero que han sido admitidos
            JOptionPane.showMessageDialog(null, "Se ha admitido a " + ChicosAdmitidos + " alumnos chicos y " + ChicasAdmitidas + " alumnas chicas.");

    }
}