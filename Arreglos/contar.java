package Arreglos;
import java.util.Scanner;
public class contar {

    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        int[] num = new int[8];
        int pos = 0;
        int neg = 0;

        for (int i = 0; i < num.length; i ++) {
            System.out.println("Ingrese el numero " + (i + 1) + ":");
            num [i] = sc.nextInt();
            
            if (num[i] > 0){
                pos ++;
            
            }else{
                neg ++;
            }

            
        }
        System.out.println("Positivos " + pos);
        System.out.println("Negativos " + neg);
    }
    
}
