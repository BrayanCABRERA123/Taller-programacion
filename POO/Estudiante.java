package POO;

import java.util.Scanner;

public class Estudiante {
    private String nombre;
    private double[] notas;

    public Estudiante(String nombre, double[] notas){
        this.nombre=nombre;
        this.notas=notas;
    }

    public double calcularPromedio() {
        double suma = 0;
        for (double n : notas) {
            suma += n;
        }
        return suma / notas.length;
    }


    public void determinarAprobado() {
        double promedio = calcularPromedio();
        System.out.println("Estudiante: " + nombre);
        System.out.println("Promedio: " + promedio);

        if (promedio >= 3.0){
            System.out.println("Aprobado");
        }else{
            System.out.println("Reprobado");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el nombre del estudiante: ");
        String nombre = sc.nextLine();

        System.out.print("¿Cuántas notas desea ingresar?: ");
        int cantidad = sc.nextInt();

        double[] notas = new double[cantidad];
        for (int i = 0; i < cantidad; i++) {
            System.out.print("Ingrese la nota " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
        }

        Estudiante e1 = new Estudiante( nombre,notas);

        e1.determinarAprobado();
    }
    
}
