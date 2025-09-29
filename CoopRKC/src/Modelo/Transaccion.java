package Modelo;

public interface Transaccion {
    void ejecutar(Cuenta cuenta); // Aplica la transacción sobre una cuenta
    double getMonto();            // Devuelve el monto de la transacción
}
