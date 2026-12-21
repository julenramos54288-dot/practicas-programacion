import java.util.ArrayList;

public class Pelicula {
    private String titulo,tipo;
    private int ano,duraccion;
    private ArrayList<Estudio> estudios;

    public Pelicula(String titulo, String tipo, int ano, int duraccion, ArrayList<Estudio> estudios) {
        this.titulo = titulo;
        this.tipo = tipo;
        this.ano = ano;
        this.duraccion = duraccion;
        this.estudios = estudios;
    }

    public int getDuraccion() {
        return duraccion;
    }

    public String getTitulo() {
        return titulo;
    }

    public ArrayList<Estudio> getEstudios() {
        return estudios;
    }
}
