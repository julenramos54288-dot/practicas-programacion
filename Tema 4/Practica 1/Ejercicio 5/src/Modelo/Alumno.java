package Modelo;

public class Alumno {
    private String nombre,apellido,dni;

    public Alumno(String nombre, String apellido, String dni) throws Exception {
        this.nombre = nombre;
        this.apellido = apellido;
        if(this.dni.matches("[0-9]{8}[A-Z]")){
        this.dni = dni;
        }else{
            throw new Exception("DNI invlaido");
        }
    }
}
