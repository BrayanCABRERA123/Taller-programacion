package porgramacionCiclica;
import java.util.Scanner;
public class tablaMultiplicar {

    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Registra un numero del cual quiera saber la tabla de multiplicar");
        int numero = sc.nextInt();

        for(int iteracio=1; iteracio<=10; iteracio++){
            System.out.println(numero + "X" + iteracio + "=" + (numero*iteracio));
        }
    }
    
}
