package porgramacionCiclica;
import java.util.Scanner;

public class nNotas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("¿Cuántas notas desea ingresar? ");
    int cantidad = sc.nextInt();
    
    int contador = 0;
    double sumaNotas = 0;
    double nota;
    
    do {
    System.out.print("Ingrese la nota " + (contador + 1) + ": ");
    nota = sc.nextDouble();
    sumaNotas += nota;
    contador++;
    } while (contador < cantidad);
    
    double promedio = sumaNotas / cantidad;
    System.out.println("El promedio general es: " + promedio);
    
    }
    
}
