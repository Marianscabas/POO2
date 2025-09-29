import Modelo.*;
import Gestion.Cooperativa;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // 1. CREAR COOPERATIVA
        Cooperativa coop = new Cooperativa("CoopRKC");

        // 2. CREAR CUENTAS
        Cuenta cuenta1 = new Cuenta("111", 1200000);
        Cuenta cuenta2 = new Cuenta("222", 2000000);
        CuentaAhorros cuenta3 = new CuentaAhorros("333", 500000, 0.02);
        Cuenta cuenta4 = new Cuenta("444", 100000);

        // 3. CREAR SOCIOS CON SUS CUENTAS
        Socio socio1 = new Socio("Anderson", "10101010", new ArrayList<>(List.of(cuenta1, cuenta2)));
        Socio socio2 = new Socio("Juanito", "20202020", new ArrayList<>(List.of(cuenta3)));
        Socio socio3 = new Socio("Pedrito", "303030", new ArrayList<>(List.of(cuenta4)));

        // 4. REGISTRAR SOCIOS EN LA COOPERATIVA
        System.out.println("----- SOCIOS REGISTRADOS -----");
        coop.registrarSocio(socio1);
        coop.registrarSocio(socio2);
        coop.registrarSocio(socio1); // Prueba de error (cédula repetida)
        coop.registrarSocio(socio3);
        System.out.println();

        // 5. OPERACIONES EN CUENTAS
        System.out.println("----- OPERACIONES DE CUENTAS -----");
        cuenta1.depositar(200000);
        cuenta2.retirar(800000);
        cuenta3.aplicarInteres();
        System.out.println();

        // 6. TRANSACCIONES USANDO INTERFAZ
        System.out.println("----- TRANSACCIONES DE CUENTAS -----");
        Transaccion deposito = new Deposito(400000);
        Transaccion retiro = new Retiro(500000);
        deposito.ejecutar(cuenta1);
        retiro.ejecutar(cuenta1);
        System.out.println("Saldo final de cuenta1: " + cuenta1.getSaldo());
        System.out.println("Saldo final de cuenta2: " + cuenta2.getSaldo());
        System.out.println("Saldo final de cuenta3: " + cuenta3.getSaldo());
        System.out.println("Saldo final de cuenta4: " + cuenta4.getSaldo());
        System.out.println();

        // 7. PROGRAMACIÓN FUNCIONAL CON STREAMS
        System.out.println("----- PROGRAMACION FUNCIONAL LISTAR SOCIOS -----");
        coop.listarSociosStream();
        System.out.println();

        System.out.println("----- OBTENER SALDO > A 500000 -----");
        coop.filtrarCuentasPorSaldo(500000);
        System.out.println();


        double total = coop.obtenerSaldoTotal();
        System.out.println("Saldo total de la cooperativa: " + total);

        // 8. GESTIÓN DE ERRORES
        cuenta1.retirar(9999999); // Error: saldo insuficiente
        socio1.getCuentas().forEach(c ->
                System.out.println("Cuenta: " + c.getNumeroCuenta() + " | Saldo: " + c.getSaldo())
        );
    }
}