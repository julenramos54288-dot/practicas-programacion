import javax.swing.*;x
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args) {
        int zona=0;
        while (zona<1|| zona>4)
         zona= Integer.parseInt(JOptionPane.showInputDialog(null,"Escoje la zona horaria que desees: \n"+" Europa/Madrid -> 1 \n"+" America/Nueva York -> 2  \n"+"Asia/Tokyo ->3 \n"+"Australia/Sydeney -> 4"));
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss ");

        switch (zona)
        {
            case 1:
                ZoneId madrid=ZoneId.of("Europe/Madrid");
                ZonedDateTime ahoraMadrid = ZonedDateTime.now(madrid);
                JOptionPane.showMessageDialog(null,"La fecha/hora es "+ahoraMadrid.format(formato));
                break;
            case 2:
                ZoneId newYork = ZoneId.of("America/New_York");
                ZonedDateTime ahoraNY = ZonedDateTime.now(newYork);
                JOptionPane.showMessageDialog(null,"La fecha/hora es "+ahoraNY.format(formato));
                break;
            case 3:
                ZoneId tokyo=ZoneId.of("Asia/Tokyo");
                ZonedDateTime ahoraTokyo = ZonedDateTime.now(tokyo);
                JOptionPane.showMessageDialog(null,"La fecha/hora es "+ahoraTokyo.format(formato));
                break;
            case 4:
                ZoneId australia=ZoneId.of("Australia/Sydney");
                ZonedDateTime ahoraAustralia = ZonedDateTime.now(australia);
                JOptionPane.showMessageDialog(null,"La fecha/hora es "+ahoraAustralia.format(formato));
                break;
        }

    }
}