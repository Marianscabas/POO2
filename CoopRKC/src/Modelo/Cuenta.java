package Modelo;

public class Cuenta {
    private String numeroCuenta;
    private double saldo;

    public Cuenta(String numeroCuenta, double saldoInicial) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldoInicial;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    // Método para depositar
    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            System.out.println("Depósito exitoso de $" + monto);
        } else {
            System.out.println("El monto a depositar debe ser positivo");
        }
    }

    // Método para retirar
    public void retirar(double monto) {
        try {
            if (monto > saldo) {
                throw new Exception("Saldo insuficiente para retirar $" + monto);
            }
            saldo -= monto;
            System.out.println("Retiro exitoso de $" + monto);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    @Override
    public String toString() {
        return "Cuenta{" + "numeroCuenta='" + numeroCuenta + '\'' + ", saldo=" + saldo + '}';
    }

}
