package modelo;

import java.util.ArrayList;

public class Alimento {

    private String idProducto;
    private String nombre;
    private double precio;

    public Alimento(String idProducto, String nombre, double precio) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getIdProducto() {
        return idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getTipo() {
        return "ALIMENTO";
    }

    public boolean isEsAlcoholica() {
        return false;
    }

    public boolean isEsCaliente() {
        return false;
    }

    public ArrayList<String> getAlergenos() {
        return new ArrayList<String>();
    }
}
