import java.util.Scanner;
public class celsius {

    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingresa los grados celsius para convertir a fahrenheit");

        int celsius = sc.nextInt();

        double fahrenheit = (celsius * 9 /5) + 32;

        System.out.println(celsius + "grados celsius a fahrenheit es: " + fahrenheit );

    }
    
}
