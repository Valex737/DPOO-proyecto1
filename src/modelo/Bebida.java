package modelo;

public class Bebida extends Alimento {

    private boolean esAlcoholica;
    private boolean esCaliente;

    public Bebida(String idProducto, String nombre, double precio,
                  boolean esAlcoholica, boolean esCaliente) {
        super(idProducto, nombre, precio);
        this.esAlcoholica = esAlcoholica;
        this.esCaliente = esCaliente;
    }

    @Override
    public boolean isEsAlcoholica() {
        return esAlcoholica;
    }

    public void setEsAlcoholica(boolean esAlcoholica) {
        this.esAlcoholica = esAlcoholica;
    }

    @Override
    public boolean isEsCaliente() {
        return esCaliente;
    }

    public void setEsCaliente(boolean esCaliente) {
        this.esCaliente = esCaliente;
    }

    @Override
    public String getTipo() {
        return "BEBIDA";
    }
}
