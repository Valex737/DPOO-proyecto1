package modelo;

import java.util.ArrayList;

public class JuegoDeMesa {

    private String idJuego;
    private String nombre;
    private int anioPublicacion;
    private String empresaMatriz;
    private int minJugadores;
    private int maxJugadores;
    private int edadMinima;
    private String categoria;
    private boolean esDificil;
    private ArrayList<CopiaJuego> copias;

    public JuegoDeMesa(String idJuego, String nombre, int anioPublicacion, String empresaMatriz,
                       int minJugadores, int maxJugadores, int edadMinima,
                       String categoria, boolean esDificil) {
        this.idJuego = idJuego;
        this.nombre = nombre;
        this.anioPublicacion = anioPublicacion;
        this.empresaMatriz = empresaMatriz;
        this.minJugadores = minJugadores;
        this.maxJugadores = maxJugadores;
        this.edadMinima = edadMinima;
        this.categoria = categoria;
        this.esDificil = esDificil;
        this.copias = new ArrayList<CopiaJuego>();
    }

    public String getIdJuego() {
        return idJuego;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getAnioPublicacion() {
        return anioPublicacion;
    }

    public void setAnioPublicacion(int anioPublicacion) {
        this.anioPublicacion = anioPublicacion;
    }

    public String getEmpresaMatriz() {
        return empresaMatriz;
    }

    public void setEmpresaMatriz(String empresaMatriz) {
        this.empresaMatriz = empresaMatriz;
    }

    public int getMinJugadores() {
        return minJugadores;
    }

    public void setMinJugadores(int minJugadores) {
        this.minJugadores = minJugadores;
    }

    public int getMaxJugadores() {
        return maxJugadores;
    }

    public void setMaxJugadores(int maxJugadores) {
        this.maxJugadores = maxJugadores;
    }

    public int getEdadMinima() {
        return edadMinima;
    }

    public void setEdadMinima(int edadMinima) {
        this.edadMinima = edadMinima;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public boolean isEsDificil() {
        return esDificil;
    }

    public void setEsDificil(boolean esDificil) {
        this.esDificil = esDificil;
    }

    public ArrayList<CopiaJuego> getCopias() {
        return copias;
    }
}
