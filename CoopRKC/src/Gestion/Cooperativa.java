package Gestion;

import Modelo.Cuenta;
import Modelo.Socio;
import java.util.ArrayList;
import java.util.List;

public class Cooperativa {
    private String nombre;
    private List<Socio> socios;

    public Cooperativa(String nombre) {
        this.nombre = nombre;
        this.socios = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public List<Socio> getSocios() {
        return socios;
    }

    // Registrar socio
    public void registrarSocio(Socio socio) {
        boolean existe = socios.stream()
                .anyMatch(s -> s.getCedula().equals(socio.getCedula()));

        if (!existe) {
            socios.add(socio);
            System.out.println("Socio registrado: " + socio.getNombre());
        } else {
            System.out.println("Error: ya existe un socio con la cédula " + socio.getCedula());
        }
    }

    // Listar socios
    public void listarSocios() {
        System.out.println("Socios registrados en " + nombre + ":");
        socios.forEach(s -> System.out.println("- " + s.getNombre() + " (Cédula: " + s.getCedula() + ")"));
    }

    // Listar socios registrados usando stream
    public void listarSociosStream() {
        System.out.println("Lista de socios (usando stream):");
        socios.stream()
                .map(s -> "- " + s.getNombre() + " (Cédula: " + s.getCedula() + ")")
                .forEach(System.out::println);
    }

    // Filtrar cuentas con saldo mayor a un valor
    public void filtrarCuentasPorSaldo(double limite) {
        System.out.println("Cuentas con saldo mayor a " + limite + ":");
        socios.stream()
                .flatMap(s -> s.getCuentas().stream()) // aplanar lista de cuentas de cada socio
                .filter(c -> c.getSaldo() > limite)
                .forEach(c -> System.out.println("Cuenta: " + c.getNumeroCuenta() + ", Saldo: " + c.getSaldo()));
    }

    // Obtener la suma total de saldos de la cooperativa
    public double obtenerSaldoTotal() {
        return socios.stream()
                .flatMap(s -> s.getCuentas().stream())
                .mapToDouble(Cuenta::getSaldo)
                .sum();
    }
}
