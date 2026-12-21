package Modelo;

public class Libro {
    private Autor autor;
    private String titulo,editorial;
    private int cantidad;

    public Libro(int cantidad, String editorial, String titulo, Autor autor) {
        this.cantidad = cantidad;
        this.editorial = editorial;
        this.titulo = titulo;
        this.autor = autor;
    }
}
