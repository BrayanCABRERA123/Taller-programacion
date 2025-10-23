package POO;

public class Producto {

    private String nombre;
    private Double precio;
    private int cantidad;

    public Producto(String nombre, Double precio, int cantidad){
        this.nombre=nombre;
        this.precio=precio;
        this.cantidad=cantidad;
    }

    public double calcularTotal(){
        return precio * cantidad;
    }

   public double aplicarDescuento() {
        double total = calcularTotal();
        double porcentaje = 10;
        double descuento = total * (porcentaje/ 100);
        return total - descuento;
    }

    public static void main(String[]args){

        Producto p1 = new Producto("Naranja",3.15,14);

        System.out.println("Total sin descuento: " + p1.calcularTotal());

        System.out.println("Total con el descuento aplicado " + p1.aplicarDescuento());
    }
}
