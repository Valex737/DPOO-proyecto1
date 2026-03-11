package modelo;

import java.util.ArrayList;

public class Venta {

    private String idVenta;
    private String fecha;
    private double subtotal;
    private double impuestos;
    private double propina;
    private double total;
    private double puntosFidelidad;
    private String tipo;           // "CAFETERIA" o "TIENDA"
    private String idUsuario;
    private String idMesa;
    private ArrayList<RegistroCompras> registros;

    public Venta(String idVenta, String fecha, double subtotal, double impuestos,
                 double propina, double total, double puntosFidelidad,
                 String tipo, String idUsuario, String idMesa) {
        this.idVenta = idVenta;
        this.fecha = fecha;
        this.subtotal = subtotal;
        this.impuestos = impuestos;
        this.propina = propina;
        this.total = total;
        this.puntosFidelidad = puntosFidelidad;
        this.tipo = tipo;
        this.idUsuario = idUsuario;
        this.idMesa = idMesa;
        this.registros = new ArrayList<RegistroCompras>();
    }

    public String getIdVenta() {
        return idVenta;
    }

    public String getFecha() {
        return fecha;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    public double getImpuestos() {
        return impuestos;
    }

    public void setImpuestos(double impuestos) {
        this.impuestos = impuestos;
    }

    public double getPropina() {
        return propina;
    }

    public void setPropina(double propina) {
        this.propina = propina;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public double getPuntosFidelidad() {
        return puntosFidelidad;
    }

    public void setPuntosFidelidad(double puntosFidelidad) {
        this.puntosFidelidad = puntosFidelidad;
    }

    public String getTipo() {
        return tipo;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public String getIdMesa() {
        return idMesa;
    }

    public ArrayList<RegistroCompras> getRegistros() {
        return registros;
    }
}
