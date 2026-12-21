import javax.swing.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        Estudio e1 = new Estudio("Warner Bros", "Burbank", "4000 Warner Blvd", "www.warnerbros.com", "Estados Unidos", LocalDate.of(1923, 4, 4), 818954);
        Estudio e2 = new Estudio("Universal Pictures", "Universal City", "100 Universal City Plaza", "www.universalpictures.com", "Estados Unidos", LocalDate.of(1912, 4, 30), 818777);
        Estudio e3 = new Estudio("Studio Ghibli", "Koganei", "1-4-25 Kajinocho", "www.ghibli.jp", "Japón", LocalDate.of(1985, 6, 15), 422775);
        Estudio e4 = new Estudio("Pathé", "París", "2 Rue Lamennais", "www.pathe.com", "Francia", LocalDate.of(1896, 1, 1), 158699);
        Estudio e5 = new Estudio("Pixar", "Emeryville", "1200 Park Ave", "www.pixar.com", "Estados Unidos", LocalDate.of(1986, 2, 3), 510922);

        Pelicula p1 = new Pelicula("Los tres mosqueteros", "Aventuras", 2023, 121,
                new ArrayList<>(Arrays.asList(e4, e2)));
        Pelicula p2 = new Pelicula("Parque Jurásico", "Aventuras", 1993, 127,
                new ArrayList<>(Arrays.asList(e2, e1)));
        Pelicula p3 = new Pelicula("El viaje de Chihiro", "Animación", 2001, 125,
                new ArrayList<>(Arrays.asList(e3)));
        Pelicula p4 = new Pelicula("Origen", "Ciencia ficción", 2010, 148,
                new ArrayList<>(Arrays.asList(e1, e2, e4)));
        Pelicula p5 = new Pelicula("Toy Story", "Animación", 1995, 81,
                new ArrayList<>(Arrays.asList(e5)));

        ArrayList<Pelicula> peliculas = new ArrayList<>();
        peliculas.add(p1);
        peliculas.add(p2);
        peliculas.add(p3);
        peliculas.add(p4);
        peliculas.add(p5);

        peliculaMasLarga(peliculas);
        estudioMasPelis(peliculas);
    }

    public static void peliculaMasLarga(ArrayList<Pelicula> peliculas) {
        int duraMax = 0;
        String nomMax = "";
        StringBuilder estudiosMax = new StringBuilder();
        for (Pelicula pelicula : peliculas) {
            if (pelicula.getDuraccion() > duraMax) {
                duraMax = pelicula.getDuraccion();
                nomMax = pelicula.getTitulo();
                estudiosMax.replace(0, estudiosMax.length() + 1, " ");
                for (Estudio estudio : pelicula.getEstudios()) {
                    estudiosMax.append(estudio.getNombre()).append(", ");
                }
            }
        }

        JOptionPane.showMessageDialog(null, "La pelicula de duracion mas larga es " + nomMax + " y fue creada por " + estudiosMax);
    }

    public static void estudioMasPelis(ArrayList<Pelicula> peliculas) {
        Map<String, Integer> cantidadPelis = new HashMap<>();

        for (Pelicula pelicula : peliculas) {
            for (Estudio estudio : pelicula.getEstudios()) {
                cantidadPelis.merge(estudio.getNombre(), 1, Integer::sum);
            }
        }

        String nomMax = "";
        int max = 0;

        for (Map.Entry<String, Integer> entrada : cantidadPelis.entrySet()) {
            if (entrada.getValue() > max) {
                max = entrada.getValue();
                nomMax = entrada.getKey();
            }
        }
        JOptionPane.showMessageDialog(null,"El estudio con mas pelis es "+nomMax);

    }
}