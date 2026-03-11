package modelo;

import java.util.ArrayList;

public class Prestamo {

    private String idPrestamo;
    private String fechaPrestamo;
    private String fechaDevolucion;
    private String idUsuario;
    private String idMesa;
    private boolean activo;
    private ArrayList<CopiaJuego> copias;

    public Prestamo(String idPrestamo, String fechaPrestamo, String idUsuario, String idMesa) {
        this.idPrestamo = idPrestamo;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucion = null;
        this.idUsuario = idUsuario;
        this.idMesa = idMesa;
        this.activo = true;
        this.copias = new ArrayList<CopiaJuego>();
    }

    public String getIdPrestamo() {
        return idPrestamo;
    }

    public String getFechaPrestamo() {
        return fechaPrestamo;
    }

    public String getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(String fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public String getIdMesa() {
        return idMesa;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public ArrayList<CopiaJuego> getCopias() {
        return copias;
    }
}
