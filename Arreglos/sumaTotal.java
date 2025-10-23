package Arreglos;
import java.util.Scanner;
public class sumaTotal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numero = new int[5];
        int suma = 0;

        for (int i=0; i <5; i ++){
            System.out.println("Ingrese el numero" + (i + 1) + ":");
            numero[i] = sc.nextInt();
            suma = numero[i] + suma;

        }
        System.out.println("La suma total es: "+ suma);

    }
    
}
