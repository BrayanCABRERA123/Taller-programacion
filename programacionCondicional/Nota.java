package programacionCondicional;
import java.util.Scanner;
public class Nota {
    public static void main(String[]args){

    System.out.println("Las notas se van a manejar con numeros enteros");
     Scanner sc = new Scanner(System.in);
     System.out.println("Nota 1");
     int not1= sc.nextInt();
     System.out.println("Nota 2");
     int not2= sc.nextInt();
     System.out.println("Nota 3");
     int not3= sc.nextInt();
     System.out.println("Nota 4");
     int not4= sc.nextInt();

     int nota= (not1+not2+not3+not4) / 4;


     System.out.println("La categoria es: ");  
     switch (nota) {
    case 5 -> System.out.println("Excelente");
    case 3, 4 -> System.out.println("Bueno");
    case 2, 1 -> System.out.println("Insuficiente");
    default -> System.out.println("Nota no válida");
}


    }
}
