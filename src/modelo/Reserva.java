package modelo;

public class Reserva {

    private String idReserva;
    private String idMesa;
    private String idCliente;
    private int numeroPersonas;
    private int numeroNinos;
    private int numeroJovenes;

    public Reserva(String idReserva, String idMesa, String idCliente,
                   int numeroPersonas, int numeroNinos, int numeroJovenes) {
        this.idReserva = idReserva;
        this.idMesa = idMesa;
        this.idCliente = idCliente;
        this.numeroPersonas = numeroPersonas;
        this.numeroNinos = numeroNinos;
        this.numeroJovenes = numeroJovenes;
    }

    public String getIdReserva() {
        return idReserva;
    }

    public String getIdMesa() {
        return idMesa;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public int getNumeroPersonas() {
        return numeroPersonas;
    }

    public int getNumeroNinos() {
        return numeroNinos;
    }

    public int getNumeroJovenes() {
        return numeroJovenes;
    }
}
