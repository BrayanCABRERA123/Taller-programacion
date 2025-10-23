package POO;

public class CuentaBancaria {
    private String titular;
    private double saldo;

    public CuentaBancaria(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    public void depositar(double monto) {
        saldo = monto + saldo;
        System.out.println("Depósito de $" + monto + " realizado.");
    }

    public void retirar(double monto) {
        if (monto <= saldo) {
            saldo = monto - saldo;
            System.out.println("Retiro de $" + monto + " realizado.");
        } else {
            System.out.println("Saldo insuficiente.");
        }
    }

    public void mostrarSaldo() {
        System.out.println("Saldo actual de " + titular + ": $" + saldo);
    }

    public static void main(String[] args) {
        CuentaBancaria cb = new CuentaBancaria("Brayan", 20000);

        

        
    }
}

