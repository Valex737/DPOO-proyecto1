package modelo;

public class CopiaJuego {

    private String idCopia;
    private String idJuego;
    private String estado;
    private boolean disponible;

    public CopiaJuego(String idCopia, String idJuego, String estado, boolean disponible) {
        this.idCopia = idCopia;
        this.idJuego = idJuego;
        this.estado = estado;
        this.disponible = disponible;
    }

    public String getIdCopia() {
        return idCopia;
    }

    public String getIdJuego() {
        return idJuego;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
}
