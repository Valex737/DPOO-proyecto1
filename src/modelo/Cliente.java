package modelo;

import java.util.ArrayList;

public class Cliente extends Usuario {

    private int edad;
    private double puntosFidelidad;
    private ArrayList<Venta> ventas;
    private ArrayList<JuegoFavorito> juegosFavoritos;
    private ArrayList<Reserva> reservas;

    public Cliente(String idUsuario, String login, String password, String nombre, int edad) {
        super(idUsuario, login, password, nombre);
        this.edad = edad;
        this.puntosFidelidad = 0;
        this.ventas = new ArrayList<Venta>();
        this.juegosFavoritos = new ArrayList<JuegoFavorito>();
        this.reservas = new ArrayList<Reserva>();
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public double getPuntosFidelidad() {
        return puntosFidelidad;
    }

    public void setPuntosFidelidad(double puntosFidelidad) {
        this.puntosFidelidad = puntosFidelidad;
    }

    public ArrayList<Venta> getVentas() {
        return ventas;
    }

    public ArrayList<JuegoFavorito> getJuegosFavoritos() {
        return juegosFavoritos;
    }

    public ArrayList<Reserva> getReservas() {
        return reservas;
    }
}
