package modelo;

import java.util.ArrayList;

public class Empleado extends Usuario {

    private String codigoDescuento;
    private boolean enTurno;
    private ArrayList<Turno> turnos;
    private ArrayList<Sugerencia> sugerencias;
    private ArrayList<Prestamo> prestamos;
    private ArrayList<JuegoFavorito> juegosFavoritos;
    private ArrayList<Venta> ventas;

    public Empleado(String idUsuario, String login, String password, String nombre, String codigoDescuento) {
        super(idUsuario, login, password, nombre);
        this.codigoDescuento = codigoDescuento;
        this.enTurno = false;
        this.turnos = new ArrayList<Turno>();
        this.sugerencias = new ArrayList<Sugerencia>();
        this.prestamos = new ArrayList<Prestamo>();
        this.juegosFavoritos = new ArrayList<JuegoFavorito>();
        this.ventas = new ArrayList<Venta>();
    }

    public String getCodigoDescuento() {
        return codigoDescuento;
    }

    public String getTipo() {
        return "EMPLEADO";
    }

    public ArrayList<String> getJuegosAprendidos() {
        return new ArrayList<String>();
    }

    public boolean isEnTurno() {
        return enTurno;
    }

    public void setEnTurno(boolean enTurno) {
        this.enTurno = enTurno;
    }

    public ArrayList<Turno> getTurnos() {
        return turnos;
    }

    public ArrayList<Sugerencia> getSugerencias() {
        return sugerencias;
    }

    public ArrayList<Prestamo> getPrestamos() {
        return prestamos;
    }

    public ArrayList<JuegoFavorito> getJuegosFavoritos() {
        return juegosFavoritos;
    }

    public ArrayList<Venta> getVentas() {
        return ventas;
    }
}
