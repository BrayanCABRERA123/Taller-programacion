package POO;

public class Rectangulo {
    private double base;
    private double altura;

    public Rectangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    public double calcularArea() {
        return base * altura;
    }

    public double calcularPerimetro() {
        return 2 * (base + altura);
    }

    public static void main(String[] args) {
        
        Rectangulo r1 = new Rectangulo(8,5);
        System.out.println("El area del rectangulo es: "+ r1.calcularArea());
        System.out.println("El perimetro del rectangulo es: "+ r1.calcularPerimetro());
    }
}
