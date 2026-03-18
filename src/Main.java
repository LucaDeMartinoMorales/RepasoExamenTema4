import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Circulo c = new Circulo(2, "Circulo 1");
        Rectangulo r = new Rectangulo(3,4, "Cuadrado 1");
        Triangulo t = new Triangulo(1,2,3, "Triangulo 1");

        ArrayList<Figura> figuras = new ArrayList<>();
        figuras.add(c);
        figuras.add(r);
        figuras.add(t);

        for (Figura figura : figuras){
            System.out.println(figura.calcularPerimetro());
            System.out.println(figura.calcularArea());
            figura.mostrarFigura();
            ((Dibujar)figura).dibujar();
        }
    }
}
