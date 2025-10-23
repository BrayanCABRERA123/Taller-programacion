package programacionCondicional;
import java.util.Scanner;
public class mayorEdad {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingresa tu edad");
        int edad = sc.nextInt();

        if(edad >= 18){
            System.out.println("Es mayor de edad");
        }else{
            System.out.println("NO es mayor de edad");
        }

    }
}
