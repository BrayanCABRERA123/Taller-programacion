package programacionCondicional;
import java.util.Scanner;
public class numeroMayor {

    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingresa el primer numero");
        double num1 = sc.nextDouble();
        System.out.println("Ingresa el segundo numero");
        double num2 = sc.nextDouble();
        System.out.println("Ingresa el tercer numero");
        double num3 = sc.nextDouble();

        if(num1 > num2 & num1>num3){
            System.out.println("El numero " + num1 + " es el mayor");
        } else if( num2>num1 & num2>num3){
            System.out.println("El numero " + num2 + " es el mayor");
        } else{
            System.out.println("El numero " + num3 + " es el mayor");
        }
    }
    
}
