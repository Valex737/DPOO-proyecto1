package modelo;

import java.util.ArrayList;

public class Cocinero extends Empleado {

    private ArrayList<Alimento> alimentos;

    public Cocinero(String idUsuario, String login, String password, String nombre, String codigoDescuento) {
        super(idUsuario, login, password, nombre, codigoDescuento);
        this.alimentos = new ArrayList<Alimento>();
    }

    public ArrayList<Alimento> getAlimentos() {
        return alimentos;
    }

    @Override
    public String getTipo() {
        return "COCINERO";
    }
}
