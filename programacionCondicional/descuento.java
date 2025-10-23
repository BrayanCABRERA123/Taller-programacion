package programacionCondicional;
import java.util.Scanner;
public class descuento {

    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingresa el valor total a pagar" );
        double total = sc.nextDouble();

        if(total > 100000){
            double descuento = total- (total* 0.10);
            System.out.println("El total a pagar con el descuento es: " + descuento);
        }else{
            System.out.println("Valor " + total);
        }

        
    }
    
}
