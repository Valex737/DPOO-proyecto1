package modelo;

import java.util.ArrayList;

public class Inventario {

    private ArrayList<JuegoDeMesa> juegos;
    private ArrayList<CopiaJuego> copias;

    public Inventario() {
        this.juegos = new ArrayList<JuegoDeMesa>();
        this.copias = new ArrayList<CopiaJuego>();
    }

    public ArrayList<JuegoDeMesa> getJuegos() {
        return juegos;
    }

    public ArrayList<CopiaJuego> getCopias() {
        return copias;
    }
}
