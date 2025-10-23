package porgramacionCiclica;
import java.util.Scanner;

public class sumaN {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
    System.out.print("Ingrese un número N: ");
    int N = sc.nextInt();
    int suma = 0;
    
    for (int i = 1; i <= N; i++) {
    suma += i;
    }
    
    System.out.println("La suma de los primeros " + N + " numeros es: " + suma);
    
    }

}
