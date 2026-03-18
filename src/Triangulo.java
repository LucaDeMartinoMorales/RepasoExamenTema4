public class Triangulo extends Figura implements Dibujar {
    public int lado1;
    public int lado2;
    public int lado3;

    public Triangulo(int lado1, int lado2, int lado3, String nombre) {
        super(nombre);
        this.lado1 = lado1;
        this.lado2 = lado2;
        this.lado3 = lado3;
    }

    @Override
    public double calcularArea(){
        double s = (lado1*lado2*lado3)/2.0;
        return Math.sqrt(s*(s-lado1)*(s-lado2)*(s-lado3));
    }

    @Override
    public double calcularPerimetro(){
        double perimetro = lado1+lado2+lado3;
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
