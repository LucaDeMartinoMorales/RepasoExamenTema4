public class Rectangulo extends Figura implements Dibujar{
    public int lado1;
    public int lado2;

    public Rectangulo(int lado1, int lado2, String nombre) {
        super(nombre);
        this.lado1 = lado1;
        this.lado2 = lado2;
    }

    @Override
    public double calcularArea(){
        return lado1+lado2;
    }

    @Override
    public double calcularPerimetro(){
        double perimetro = 2*(lado1+lado2);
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
