import java.time.LocalDate;

public class Estudio {
    private String nombre,ciudad,direccion,web,pais;
    private LocalDate fecchaCreacion;
    private int telefono;
    private Pelicula pelicula;

    public Estudio(String nombre, String ciudad, String direccion, String web, String pais, LocalDate fecchaCreacion, int telefono) {
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.direccion = direccion;
        this.web = web;
        this.pais = pais;
        this.fecchaCreacion = fecchaCreacion;
        this.telefono = telefono;
    }

    public String getNombre() {
        return nombre;
    }
}
