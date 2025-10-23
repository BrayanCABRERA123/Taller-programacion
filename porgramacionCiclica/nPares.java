package porgramacionCiclica;

public class nPares {
    public static void main(String[]args){
        int contador=1;
        int pares=0;

        while (contador<=50) {
            if(contador %2 ==0){
                pares ++;

            }
            contador ++;
            
        }
        System.out.println("Hay " + pares + " números pares entre 1 y 50.");
    }
    


    
}
