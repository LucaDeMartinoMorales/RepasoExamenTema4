public class Circulo extends Figura implements Dibujar{
    public String nombre;
    public int radio;

    public Circulo(int radio, String nombre) {
        super(nombre);
        this.radio = radio;
    }

    @Override
    public double calcularArea(){
        double s = Math.PI*radio*radio;
        return s;
    }

    @Override
    public double calcularPerimetro(){
        double perimetro = 2*Math.PI * radio;
        return perimetro;
    }

    @Override
    public void mostrarFigura() {
        super.mostrarFigura();
    }

    @Override
    public void dibujar(){
        System.out.println("Dibujando ...... " + nombre);
    }
}
