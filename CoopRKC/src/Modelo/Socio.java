package Modelo;

import java.util.List;

public class Socio {
    private String nombre;
    private String cedula;
    private List<Cuenta> cuentas;

    public Socio(String nombre, String cedula, List<Cuenta> cuentas) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.cuentas = cuentas;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCedula() {
        return cedula;
    }
    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public List<Cuenta> getCuentas() {
        return cuentas;
    }
    public void setCuentas(List<Cuenta> cuentas) {
        this.cuentas = cuentas;
    }
}
