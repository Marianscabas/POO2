package Modelo;

public class CuentaAhorros  extends Cuenta {
    private double interes;

    public CuentaAhorros(String numeroCuenta, double saldoInicial, double interes) {
        super(numeroCuenta, saldoInicial);
        this.interes = interes;
    }

    public double getInteres() {
        return interes;
    }

    public void setInteres(double interes) {
        if (interes >= 0) {
            this.interes = interes;
        } else {
            System.out.println("El interés no puede ser negativo");
        }
    }

    // Método para aplicar el interés al saldo
    public void aplicarInteres() {
        double ganancia = getSaldo() * interes;
        depositar(ganancia); // reutilizamos el método depositar de Cuenta
        System.out.println("Interés aplicado: $" + ganancia);
    }
}

