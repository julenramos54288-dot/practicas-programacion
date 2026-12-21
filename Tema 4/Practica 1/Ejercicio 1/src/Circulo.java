public class Circulo {
    private double radio;

    public Circulo(double radio) {
        this.radio = radio;
    }

    public double getRadio() {
        return radio;
    }

    public void setRadio() {
        this.radio = radio;
    }
     public double longitud(){
         return 2*Math.PI*radio;
     }
    public double area(){
        return Math.PI*radio*radio;
    }
    public double volumen(){
        return 4*Math.PI*radio*radio*radio/3;
    }
    
}
