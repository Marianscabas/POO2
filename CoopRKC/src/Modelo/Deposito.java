package Modelo;

public class Deposito implements Transaccion {
    private double monto;

    public Deposito(double monto) {
        this.monto = monto;
    }

    @Override
    public void ejecutar(Cuenta cuenta) {
        cuenta.depositar(monto);
    }

    @Override
    public double getMonto() {
        return monto;
    }
}
