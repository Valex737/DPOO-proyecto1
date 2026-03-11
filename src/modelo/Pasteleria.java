package modelo;

import java.util.ArrayList;

public class Pasteleria extends Alimento {

    private ArrayList<String> alergenos;

    public Pasteleria(String idProducto, String nombre, double precio) {
        super(idProducto, nombre, precio);
        this.alergenos = new ArrayList<String>();
    }

    @Override
    public ArrayList<String> getAlergenos() {
        return alergenos;
    }

    @Override
    public String getTipo() {
        return "PASTELERIA";
    }
}
