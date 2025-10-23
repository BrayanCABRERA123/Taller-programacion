package Arreglos;
import java.util.Scanner;
public class mayorMenor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[10];

        System.out.print("Ingrese número 1: ");
        numeros[0] = sc.nextInt();

        int mayor = numeros[0];
        int menor = numeros[0];


            for (int i = 1; i < 10; i++) {
                System.out.print("Ingrese número " + (i + 1) + ": ");
                numeros[i] = sc.nextInt();

                if (numeros[i] > mayor) {
                    mayor = numeros[i];
                } else if (numeros[i] < menor) {
                    menor = numeros[i];
                }
                
            }

        System.out.println("El numero mayor es: " + mayor);
        System.out.println("El numero menor es: " + menor);
    }
}


        


   
