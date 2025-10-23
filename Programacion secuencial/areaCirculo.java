import java.util.Scanner;
public class areaCirculo {

    public  static void main(String[]args){

        double pi =3.1416;
        double radio;
        Scanner sc= new Scanner(System.in);

        System.out.println("Ingrese el radio del circulo");
        radio = sc.nextDouble();

          double perimetro = (pi * 2) * radio;
          double area =  pi * (radio*radio);
        System.out.println("El area del circulo es: " + area);
        System.out.println("El perimetro del circulo es: " + perimetro);

    }
    
}
