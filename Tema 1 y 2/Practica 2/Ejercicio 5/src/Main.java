import  javax.swing.JOptionPane;
public class Main {
    public static StringBuilder frase;
    public static void main(String[] args) {
        String prefijo;
        String sufijo;
            prefijo= JOptionPane.showInputDialog(null,"Introduce un prefijo");
            sufijo= JOptionPane.showInputDialog(null, "introduce un sufijo:");
            frase=new StringBuilder(JOptionPane.showInputDialog(null, "Introduce la palabra a analizar:"));
           ComprobarPrefijoYSufijo(prefijo,sufijo);

    }
    public static boolean IdentificarSufijo(String sufijo){
        if (frase.indexOf(sufijo)==-1)
            return false;
        else
            return true;
    }
    public static boolean IdentificarPrefijo( String prefijo){
        if (frase.indexOf(prefijo)==-1)
            return false;
        else
            return true;
    }
    public static void ComprobarPrefijoYSufijo( String prefijo,String sufijo){
        if(IdentificarSufijo(sufijo)==true && IdentificarPrefijo(prefijo)==true)
            JOptionPane.showMessageDialog(null,"La palabara contien tanto el sufijo como el prefijo");
        else if(IdentificarSufijo(sufijo)==true)
            JOptionPane.showMessageDialog(null,"La palabara contien el sufijo");
        else if(IdentificarPrefijo(prefijo)==true)
            JOptionPane.showMessageDialog(null,"La palabara contien el prefijo");

    }
}