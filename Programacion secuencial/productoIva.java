
import java.util.Scanner;
public class productoIva {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingresa el precio del producto");
        double precio = sc.nextInt();

            double IVA= precio + (precio * 0.19);
            System.out.println("El precio del producto aplicando el iva de 19% es de: " + IVA);


    }
    
}
