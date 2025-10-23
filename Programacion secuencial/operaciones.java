import java.util.Scanner;

public class operaciones{
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Ingrese el primer numero: ");
        int num1 = sc.nextInt();
        
        System.out.println("Ingrese el segundo numero: ");
        int num2 = sc.nextInt();
        
        int suma = num1 + num2;
        int resta = num1 - num2;
        int multiplicacion = num1 * num2;
        double division = num1 / num2;
        
        System.out.println("Suma: " + suma);
        System.out.println("Resta: " + resta);
        System.out.println("Multiplicacion: " + multiplicacion);

        if(num2 ==0){
            System.out.println("No se puede dividir por 0");
        }else{
            System.out.println("Division: " + division);
        }
        
    }

    
}