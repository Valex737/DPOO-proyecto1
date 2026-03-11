package modelo;

import java.util.ArrayList;

public class Mesa {

    private String idMesa;
    private String idCliente;
    private int numeroPersonas;
    private int numeroNinos;
    private int numeroJovenes;
    private boolean ocupada;
    private ArrayList<Prestamo> prestamos;

    public Mesa(String idMesa, int numeroPersonas, int numeroNinos, int numeroJovenes) {
        this.idMesa = idMesa;
        this.idCliente = null;
        this.numeroPersonas = numeroPersonas;
        this.numeroNinos = numeroNinos;
        this.numeroJovenes = numeroJovenes;
        this.ocupada = false;
        this.prestamos = new ArrayList<Prestamo>();
    }

    public String getIdMesa() {
        return idMesa;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public int getNumeroPersonas() {
        return numeroPersonas;
    }

    public void setNumeroPersonas(int numeroPersonas) {
        this.numeroPersonas = numeroPersonas;
    }

    public int getNumeroNinos() {
        return numeroNinos;
    }

    public void setNumeroNinos(int numeroNinos) {
        this.numeroNinos = numeroNinos;
    }

    public int getNumeroJovenes() {
        return numeroJovenes;
    }

    public void setNumeroJovenes(int numeroJovenes) {
        this.numeroJovenes = numeroJovenes;
    }

    public boolean isOcupada() {
        return ocupada;
    }

    public void setOcupada(boolean ocupada) {
        this.ocupada = ocupada;
    }

    public ArrayList<Prestamo> getPrestamos() {
        return prestamos;
    }
}
