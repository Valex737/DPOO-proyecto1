package modelo;

public class Usuario {

    private String idUsuario;
    private String login;
    private String password;
    private String nombre;

    public Usuario(String idUsuario, String login, String password, String nombre) {
        this.idUsuario = idUsuario;
        this.login = login;
        this.password = password;
        this.nombre = nombre;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public String getLogin() {
        return login;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
