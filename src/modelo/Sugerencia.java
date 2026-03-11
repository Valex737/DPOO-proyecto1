package modelo;

public class Sugerencia {

    private String idSugerencia;
    private String nombrePropuesto;
    private String categoria;
    private String idEmpleado;
    private String estado;   // "PENDIENTE", "APROBADA", "RECHAZADA"

    public Sugerencia(String idSugerencia, String nombrePropuesto,
                      String categoria, String idEmpleado) {
        this.idSugerencia = idSugerencia;
        this.nombrePropuesto = nombrePropuesto;
        this.categoria = categoria;
        this.idEmpleado = idEmpleado;
        this.estado = "PENDIENTE";
    }

    public String getIdSugerencia() {
        return idSugerencia;
    }

    public String getNombrePropuesto() {
        return nombrePropuesto;
    }

    public void setNombrePropuesto(String nombrePropuesto) {
        this.nombrePropuesto = nombrePropuesto;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getIdEmpleado() {
        return idEmpleado;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
