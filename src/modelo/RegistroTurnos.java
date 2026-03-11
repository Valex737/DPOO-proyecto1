package modelo;

public class RegistroTurnos {

    private String idRegistro;
    private String idEmpleadoSolicitante;
    private String idTurno;
    private String tipo;               // "CAMBIO" o "INTERCAMBIO"
    private String idEmpleadoDestino;  // solo si es INTERCAMBIO
    private String estado;             // "PENDIENTE", "APROBADA", "RECHAZADA"

    public RegistroTurnos(String idRegistro, String idEmpleadoSolicitante,
                          String idTurno, String tipo, String idEmpleadoDestino) {
        this.idRegistro = idRegistro;
        this.idEmpleadoSolicitante = idEmpleadoSolicitante;
        this.idTurno = idTurno;
        this.tipo = tipo;
        this.idEmpleadoDestino = idEmpleadoDestino;
        this.estado = "PENDIENTE";
    }

    public String getIdRegistro() {
        return idRegistro;
    }

    public String getIdEmpleadoSolicitante() {
        return idEmpleadoSolicitante;
    }

    public String getIdTurno() {
        return idTurno;
    }

    public String getTipo() {
        return tipo;
    }

    public String getIdEmpleadoDestino() {
        return idEmpleadoDestino;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
