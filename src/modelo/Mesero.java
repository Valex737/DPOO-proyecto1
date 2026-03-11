package modelo;

import java.util.ArrayList;

public class Mesero extends Empleado {

    private ArrayList<String> juegosAprendidos;
    private ArrayList<Mesa> mesas;
    private ArrayList<Prestamo> prestamos;

    public Mesero(String idUsuario, String login, String password, String nombre, String codigoDescuento) {
        super(idUsuario, login, password, nombre, codigoDescuento);
        this.juegosAprendidos = new ArrayList<String>();
        this.mesas = new ArrayList<Mesa>();
        this.prestamos = new ArrayList<Prestamo>();
    }

    @Override
    public ArrayList<String> getJuegosAprendidos() {
        return juegosAprendidos;
    }

    @Override
    public String getTipo() {
        return "MESERO";
    }

    public ArrayList<Mesa> getMesas() {
        return mesas;
    }

    public ArrayList<Prestamo> getPrestamos() {
        return prestamos;
    }
}
