package Arreglos;

import java.util.Scanner;

public class invertir {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[5];


        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Ingrese numero" + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
        }


        System.out.println("Contenido invertido:");
        for (int i = numeros.length - 1; i >= 0; i--) {
            System.out.println(numeros[i]);
        }
    }
}
