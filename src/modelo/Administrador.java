package modelo;

import java.util.ArrayList;

public class Administrador extends Usuario {

    private int capacidadMaxima;
    private ArrayList<Prestamo> historialPrestamos;
    private ArrayList<Inventario> inventarios;
    private ArrayList<JuegoDeMesa> juegos;
    private ArrayList<RegistroTurnos> registroTurnos;
    private ArrayList<Alimento> alimentos;
    private ArrayList<Sugerencia> sugerencias;

    public Administrador(String idUsuario, String login, String password, String nombre, int capacidadMaxima) {
        super(idUsuario, login, password, nombre);
        this.capacidadMaxima = capacidadMaxima;
        this.historialPrestamos = new ArrayList<Prestamo>();
        this.inventarios = new ArrayList<Inventario>();
        this.juegos = new ArrayList<JuegoDeMesa>();
        this.registroTurnos = new ArrayList<RegistroTurnos>();
        this.alimentos = new ArrayList<Alimento>();
        this.sugerencias = new ArrayList<Sugerencia>();
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public void setCapacidadMaxima(int capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
    }

    public ArrayList<Prestamo> getHistorialPrestamos() {
        return historialPrestamos;
    }

    public ArrayList<Inventario> getInventarios() {
        return inventarios;
    }

    public ArrayList<JuegoDeMesa> getJuegos() {
        return juegos;
    }

    public ArrayList<RegistroTurnos> getRegistroTurnos() {
        return registroTurnos;
    }

    public ArrayList<Alimento> getAlimentos() {
        return alimentos;
    }

    public ArrayList<Sugerencia> getSugerencias() {
        return sugerencias;
    }
}
