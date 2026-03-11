package modelo;

public class RegistroCompras {

    private String idDetalle;
    private String idVenta;
    private String idProducto;
    private int cantidad;

    public RegistroCompras(String idDetalle, String idVenta, String idProducto, int cantidad) {
        this.idDetalle = idDetalle;
        this.idVenta = idVenta;
        this.idProducto = idProducto;
        this.cantidad = cantidad;
    }

    public String getIdDetalle() {
        return idDetalle;
    }

    public String getIdVenta() {
        return idVenta;
    }

    public String getIdProducto() {
        return idProducto;
    }

    public int getCantidad() {
        return cantidad;
    }
}
