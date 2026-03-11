package modelo;

public class JuegoFavorito {

    private String idUsuario;
    private String idJuego;

    public JuegoFavorito(String idUsuario, String idJuego) {
        this.idUsuario = idUsuario;
        this.idJuego = idJuego;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public String getIdJuego() {
        return idJuego;
    }
}
