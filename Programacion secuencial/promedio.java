import java.util.Scanner;

public class promedio {

    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingresa la primer nota");
        double nota1 = sc.nextDouble();
        System.out.println("Ingresa la segunda nota");
        double nota2 =sc.nextDouble();
        System.out.println("Ingresa la tercer nota");
        double nota3 = sc.nextDouble();
        System.out.println("Ingresa la cuarta nota");
        double nota4 = sc.nextDouble();

        double prom= (nota1 + nota2 + nota3 + nota4) / 4;

        System.out.println("El promedio de las notas es: " + prom);



    }
    
}
