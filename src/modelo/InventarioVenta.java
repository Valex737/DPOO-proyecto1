package modelo;

import java.util.ArrayList;

public class InventarioVenta {

    private String idInventario;
    private ArrayList<JuegoDeMesa> juegos;
    private int cantidadDisponible;
    private double precio;

    public InventarioVenta(String idInventario, int cantidadDisponible, double precio) {
        this.idInventario = idInventario;
        this.cantidadDisponible = cantidadDisponible;
        this.precio = precio;
        this.juegos = new ArrayList<JuegoDeMesa>();
    }

    public String getIdInventario() {
        return idInventario;
    }

    public ArrayList<JuegoDeMesa> getJuegos() {
        return juegos;
    }

    public int getCantidadDisponible() {
        return cantidadDisponible;
    }

    public void setCantidadDisponible(int cantidadDisponible) {
        this.cantidadDisponible = cantidadDisponible;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
}
